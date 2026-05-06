package com.sasank.pulsewatch.repository;

import java.util.ArrayList;
import java.util.List;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.entity.HealthLog;

public class InMemoryStore {

    List<ApiConfig> apiConfigs = new ArrayList<>();
    List<HealthLog> healthLogs = new ArrayList<>();

    // add api
    public void addApi(ApiConfig api){
        apiConfigs.add(api);
    }

    public List<ApiConfig> getAllApis(){

        return apiConfigs;
    }

    //Add health log
    public void addHealthLog(HealthLog healthLog){
        healthLogs.add(healthLog);
    }

    public List<HealthLog> getHealthLogsForApi(){
        return healthLogs;
    }

}
