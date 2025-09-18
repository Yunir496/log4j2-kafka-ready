package com.example.demo;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger log = LogManager.getLogger(Main.class);

    public static void main(String[] args) throws Exception {
        log.info("Kafka appender demo started");
        for (int i = 1; i <= 5; i++) {
            log.debug("debug message #{}", i);
            log.info("info message #{}", i);
            log.warn("warn message #{}", i);
            try {
                if (i % 2 == 0) throw new IllegalStateException("boom-" + i);
            } catch (Exception e) {
                log.error("error happened", e);
            }
            Thread.sleep(250L);
        }
        log.info("Kafka appender demo finished");
    }
}
