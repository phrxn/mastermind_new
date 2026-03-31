package com.quazzom.mastermind.log;

import org.slf4j.LoggerFactory;

public class Slf4jLogger implements Logger {

    private final org.slf4j.Logger log;

    public Slf4jLogger(Class<?> clazz) {
        this.log = LoggerFactory.getLogger(clazz);
    }

    @Override
    public void error(String message, Throwable throwable) {
        log.error(message, throwable);
    }
}