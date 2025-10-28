package com.olive.customlogger.controller;

import com.olive.customlogger.service.AppService;
import com.olive.customlogger.service.UPIService;
import com.olive.customlogger.service.XMLService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class CustomLoggerController {

    private final AppService appService;
    private final UPIService upiService;
    private final XMLService xmlProcessor;

    @GetMapping("/test-logs")
    public String testLogs() {
        appService.doAppLogic();
        upiService.processUpi();
        xmlProcessor.parseXml();

        return "✅ Logs generated successfully. Check logs/app/, logs/upi/, and logs/xml/";
    }
}
