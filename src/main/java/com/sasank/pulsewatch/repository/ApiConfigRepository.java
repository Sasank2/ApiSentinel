package com.sasank.pulsewatch.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;
import com.sasank.pulsewatch.entity.ApiConfig;

@Repository
public class ApiConfigRepository {

    List<ApiConfig> apiConfigs = new ArrayList<>();

    //add api
    public void save(ApiConfig api){
        apiConfigs.add(api);
    }
    //get all apis
    public List<ApiConfig> getAllApis(){
        return apiConfigs;
    }

}
