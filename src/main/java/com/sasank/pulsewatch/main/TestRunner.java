package com.sasank.pulsewatch.main;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.enums.HttpMethod;
import com.sasank.pulsewatch.repository.InMemoryStore;
import com.sasank.pulsewatch.service.HealthCheckService;

public class TestRunner {
    public static void main(String[] args) {

        ApiConfig api = new ApiConfig();
        api.setName("GitHub");
        api.setUrl("https://api.github.com");
        api.setMethod(HttpMethod.GET);
        api.setTimeoutMs(2000);

        HealthCheckService service = new HealthCheckService(new InMemoryStore());
        service.healthCheck(api);
    }
}
