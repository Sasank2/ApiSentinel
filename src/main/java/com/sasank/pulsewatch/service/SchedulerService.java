package com.sasank.pulsewatch.service;

import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.entity.HealthLog;

@Service
public class SchedulerService {

    private final ApiConfigService apiConfigService;
    private final HealthCheckService healthCheckService;
    private final HealthLogService healthLogService;

    public SchedulerService(ApiConfigService apiConfigService, HealthCheckService healthCheckService, HealthLogService healthLogService){
        this.apiConfigService = apiConfigService;
        this.healthCheckService = healthCheckService;
        this.healthLogService = healthLogService;
    }

    @Scheduled(fixedRate = 10000)
    public void scheduler(){
    List<ApiConfig> apis = apiConfigService.getActiveApis();
    if(apis.isEmpty()){
        return;
    }
    for(ApiConfig api : apis){
        HealthLog log = healthCheckService.check(api);
        healthLogService.saveLog(log);
    }

    }

}