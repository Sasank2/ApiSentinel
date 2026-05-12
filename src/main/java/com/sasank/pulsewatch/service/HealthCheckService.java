package com.sasank.pulsewatch.service;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Instant;
import java.time.ZoneId;

import org.springframework.stereotype.Service;

import com.sasank.pulsewatch.entity.ApiConfig;
import com.sasank.pulsewatch.entity.HealthLog;
import com.sasank.pulsewatch.enums.Status;

@Service
public class HealthCheckService {

    public HealthLog check(ApiConfig api){

        long startTime = System.currentTimeMillis();
        Status status;
        String errorMessage = null;
        int statusCode;

        try {
            URL url = new URL(api.getUrl());
            //Open an HTTP connection to this URL so I can send a request and read the response.
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod(api.getMethod().name());
            conn.setConnectTimeout(api.getTimeoutMs());
            conn.setReadTimeout(api.getTimeoutMs());

            statusCode = conn.getResponseCode();
            if(statusCode >= 200 && statusCode < 300){
                status = Status.UP;
            }else {
                status = Status.DOWN;
            }
            conn.disconnect();

        } catch (Exception e) {
            status = Status.DOWN;
            statusCode = -1;
            errorMessage = e.getMessage();
        }

        long endTime = System.currentTimeMillis();
        long latencyMs = endTime - startTime;

        HealthLog log = new HealthLog();
        log.setApiId(api.getId());
        log.setStatus(status);
        log.setStatusCode(statusCode);
        log.setLatencyMs(latencyMs);
        log.setTimestamp(
            Instant.ofEpochMilli(startTime)
            .atZone(ZoneId.systemDefault())
            .toLocalDateTime());
        log.setErrorMessage(errorMessage);

        return log;
    }
}

