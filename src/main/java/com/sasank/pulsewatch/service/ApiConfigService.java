package com.sasank.pulsewatch.service;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.repository.ApiConfigRepository;

@Service
public class ApiConfigService {

    //dependency injectiondep
    private final ApiConfigRepository repo;

    public ApiConfigService(ApiConfigRepository repo){
        this.repo = repo;
    }

    public void addApi(ApiConfig apiConfig){
        repo.save(apiConfig);
    }

    public List<ApiConfig> getAllApis(){
        return repo.getAllApis();
    }

    public List<ApiConfig> getActiveApis(){

        List<ApiConfig> result = new ArrayList<>();
        for(ApiConfig config : getAllApis()){
            if(Boolean.TRUE.equals(config.getIsActive())){
                result.add(config);
            }
        }
        return result;

    }






}
