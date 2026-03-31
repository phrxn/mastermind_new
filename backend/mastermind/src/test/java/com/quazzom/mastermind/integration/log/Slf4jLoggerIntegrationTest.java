package com.quazzom.mastermind.integration.log;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.locks.LockSupport;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import com.quazzom.mastermind.log.Slf4jLogger;

import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.joran.JoranConfigurator;

class Slf4jLoggerIntegrationTest {

    private static final Path LOG_FILE = Path.of("logs", "error-current.log");

    @BeforeEach
    void setUp() throws IOException {
        configureLogbackFromProjectFile();
        Files.createDirectories(LOG_FILE.getParent());

        if (Files.exists(LOG_FILE)) {
            Files.writeString(LOG_FILE, "", StandardCharsets.UTF_8,
                    StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        }
    }

    @Test
    void shouldWriteErrorToConfiguredLogFile() throws Exception {
        Slf4jLogger logger = new Slf4jLogger(Slf4jLoggerIntegrationTest.class);
        String traceId = UUID.randomUUID().toString();
        String correlationId = "corr-" + UUID.randomUUID();
        String message = "integration-test-error-message-" + traceId;
        RuntimeException error = new RuntimeException("integration-test-exception-" + traceId);

        MDC.put("correlationId", correlationId);
        try {
            logger.error(message, error);

            boolean containsMessage = waitUntilLogContains(message, Duration.ofSeconds(3));
            boolean containsCorrelationId = waitUntilLogContains(correlationId, Duration.ofSeconds(3));

            assertTrue(Files.exists(LOG_FILE), "O arquivo logs/error-current.log deveria existir");
            assertTrue(containsMessage,
                "O arquivo de log deveria conter a mensagem de erro registrada pelo Slf4jLogger");
            assertTrue(containsCorrelationId,
                "O arquivo de log deveria conter o correlationId vindo do MDC");
        } finally {
            MDC.clear();
        }
    }

    private boolean waitUntilLogContains(String expectedText, Duration timeout) throws Exception {
        Instant deadline = Instant.now().plus(timeout);

        while (Instant.now().isBefore(deadline)) {
            if (Files.exists(LOG_FILE)) {
                String content = Files.readString(LOG_FILE, StandardCharsets.UTF_8);
                if (content.contains(expectedText)) {
                    return true;
                }
            }

            LockSupport.parkNanos(Duration.ofMillis(100).toNanos());
        }

        return false;
    }

    private void configureLogbackFromProjectFile() {
        LoggerContext context = (LoggerContext) LoggerFactory.getILoggerFactory();
        context.reset();

        JoranConfigurator configurator = new JoranConfigurator();
        configurator.setContext(context);

        try {
            var resource = Thread.currentThread().getContextClassLoader().getResource("logback-spring.xml");
            assertNotNull(resource, "Não foi possível localizar logback-spring.xml no classpath");
            configurator.doConfigure(Objects.requireNonNull(resource));
        } catch (Exception e) {
            throw new IllegalStateException("Falha ao carregar a configuração de logback-spring.xml", e);
        }
    }
}