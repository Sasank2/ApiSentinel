package com.sasank.pulsewatch.service;

import java.util.List;
import org.springframework.scheduling.annotation.Scheduled;

import com.sasank.pulsewatch.entity.ApiConfig;

public class SchedulerService {

    //ApiConfigService api;

    @Scheduled
    public void scheduler(){
    List<ApiConfig> apis = ApiConfigService.getActiveApis();

    }

}