package com.olive.customlogger.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class XMLService {
    private static final Logger log = LoggerFactory.getLogger(XMLService.class);

    public void parseXml() {
        log.info("XML logic executed");
    }
}
