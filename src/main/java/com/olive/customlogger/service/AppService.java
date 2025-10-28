package com.olive.customlogger.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AppService {
    private static final Logger log = LoggerFactory.getLogger(AppService.class);

    public void doAppLogic() {
        log.info("Application logic executed");
    }
}
