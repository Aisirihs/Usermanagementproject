package com.example.usermanager.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class ErrorController {
	private static final Logger logger = LoggerFactory.getLogger(ErrorController.class);
    @GetMapping("/errorTest")
    public String errorTest() {
        logger.error("Simulated error(adapter_123) for New Relic alert testing!");
        throw new RuntimeException("!Forced exception for alert condition test");
    }

}
