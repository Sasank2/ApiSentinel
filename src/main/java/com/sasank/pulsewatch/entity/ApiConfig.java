package com.sasank.pulsewatch.entity;

import com.sasank.pulsewatch.enums.HttpMethod;

public class ApiConfig {

    private long id;
    private String name;
    private String url;
    private HttpMethod httpMethod;
    private Integer timeout;
    private Boolean isActive;
    
    public ApiConfig() {
    }
    public ApiConfig(long id, String name, String url, HttpMethod httpMethod, Integer timeout, Boolean isActive) {
        this.id = id;
        this.name = name;
        this.url = url;
        this.httpMethod = httpMethod;
        this.timeout = timeout;
        this.isActive = isActive;
    }

    public void setId(long id) {
        this.id = id;
    }
    public long getId() {
        return id;
    }

    public HttpMethod getMethod() {
    return httpMethod;
    }

    public void setMethod(HttpMethod httpMethod) {
        this.httpMethod = httpMethod;
    }

    public Integer getTimeoutMs() {
        return timeout;
    }

    public void setTimeoutMs(Integer timeout) {
        this.timeout = timeout;
    }

    public String getUrl() {
        return url;
    }
    public void setUrl(String url) {
        this.url = url;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public Boolean getIsActive() {
    return isActive;

}

}
