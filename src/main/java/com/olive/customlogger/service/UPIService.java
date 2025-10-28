package com.olive.customlogger.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class UPIService {
    private static final Logger log = LoggerFactory.getLogger(UPIService.class);

    public void processUpi() {
        log.info("UPI logic executed");
    }
}
