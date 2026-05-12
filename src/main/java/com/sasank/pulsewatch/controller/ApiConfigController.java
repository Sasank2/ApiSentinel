package com.sasank.pulsewatch.controller;

import java.util.List;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.service.ApiConfigService;

@RestController
@RequestMapping("/api/config")
public class ApiConfigController {

    private final ApiConfigService apiConfigService;

    public ApiConfigController(ApiConfigService apiConfigService){
        this.apiConfigService = apiConfigService;
    }

    @PostMapping
    public String addApi(@RequestBody ApiConfig apiConfig) {
       apiConfigService.addApi(apiConfig);
       return "API added Successfully";
    }

    @GetMapping
    public List<ApiConfig> getAllApis(){
        return apiConfigService.getAllApis();
    }

    @GetMapping("/active")
    public List<ApiConfig> getActiveApis(){
        return apiConfigService.getActiveApis();
    }
    

}
