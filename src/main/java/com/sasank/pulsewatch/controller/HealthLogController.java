package com.sasank.pulsewatch.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sasank.pulsewatch.entity.HealthLog;
import com.sasank.pulsewatch.service.HealthLogService;

@RestController
@RequestMapping("/api/logs")
public class HealthLogController {

    private final HealthLogService healthLogService;

    public HealthLogController(HealthLogService healthLogService){
        this.healthLogService = healthLogService;
    }


    @GetMapping
    public List<HealthLog> getAllLogs(){
        return healthLogService.getAllLogs();
    }
    
}