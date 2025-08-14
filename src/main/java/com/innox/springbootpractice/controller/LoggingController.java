package com.innox.springbootpractice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
public class LoggingController {

    // Create logger for this class
    private static final Logger logger = LoggerFactory.getLogger(LoggingController.class);

    @GetMapping("/logtest")
    public String testLogging() {

        logger.trace("TRACE: This is trace message - very detailed");
        logger.debug("DEBUG: This is debug message - for developers");
        logger.info("INFO: This is info message - general status");
        logger.warn("WARN: This is warning - something unusual");
        logger.error("ERROR: This is error - something went wrong");

        return "Logging test completed. Check console and demoAppLogger.log file.";
    }
}
