package com.sasank.pulsewatch.entity;

import java.time.LocalDateTime;
import com.sasank.pulsewatch.enums.Status;

public class HealthLog {

    private long id;
    private long apiId;
    private LocalDateTime timestamp;
    private Status status;
    private Integer statusCode;
    private long latencyMs;
    private String errorMessage;

    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public Status getStatus() {
        return status;
    }


    public Integer getStatusCode() {
        return statusCode;
    }


    public long getLatencyMs() {
        return latencyMs;
    }


    public String getErrorMessage() {
        return errorMessage;
    }


    public void setId(long id) {
        this.id = id;
    }


    public void setApiId(long apiId) {
        this.apiId = apiId;
    }


    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }


    public void setStatus(Status status) {
        this.status = status;
    }


    public void setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
    }


    public void setLatencyMs(long latencyMs) {
        this.latencyMs = latencyMs;
    }


    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }


    public Long getApiId() {
        return apiId;
    }
    public long getId() {
        return id;
    }

}
