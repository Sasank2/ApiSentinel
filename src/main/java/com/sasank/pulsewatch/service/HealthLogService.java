package com.sasank.pulsewatch.service;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sasank.pulsewatch.entity.HealthLog;
import com.sasank.pulsewatch.repository.HealthLogRepository;


@Service
public class HealthLogService {

    private final HealthLogRepository repo;

    public HealthLogService(HealthLogRepository repo){
        this.repo = repo;
    }

    public void saveLog(HealthLog healthLog){
        repo.save(healthLog);
    }

    public List<HealthLog> getAllLogs(){
        return repo.findAll();
    }
    
    public List<HealthLog> getLogsByApiId(Long apiId){
        return repo.findByApiId(apiId);

    }
   


}
