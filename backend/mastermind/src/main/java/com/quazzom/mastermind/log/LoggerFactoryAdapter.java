package com.quazzom.mastermind.log;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LoggerFactoryAdapter {

    private static final Map<Class<?>, Logger> loggers = new ConcurrentHashMap<>();

    public static Logger getLogger(Class<?> clazz) {
        return loggers.computeIfAbsent(clazz, Slf4jLogger::new);
    }
}