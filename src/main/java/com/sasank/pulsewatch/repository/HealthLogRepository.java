package com.sasank.pulsewatch.repository;

import org.springframework.stereotype.Repository;

import com.sasank.pulsewatch.entity.HealthLog;
import java.util.ArrayList;
import java.util.List;

@Repository
public class HealthLogRepository {

    List<HealthLog> healthLogs = new ArrayList<>();

    public void save(HealthLog log){
        healthLogs.add(log);
    }

    public List<HealthLog> findByApiId(Long apiId){
        List<HealthLog> result = new ArrayList<>();
        for(HealthLog log : healthLogs){
            if(apiId.equals(log.getApiId())){
                result.add(log);
            }
        }
        return result;
    }

    public List<HealthLog> findAll(){
        return healthLogs;
    }

    
}