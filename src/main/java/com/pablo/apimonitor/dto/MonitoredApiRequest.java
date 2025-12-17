package com.pablo.apimonitor.dto;

import jakarta.validation.constraints.NotBlank;

public class MonitoredApiRequest {

    @NotBlank
    private String name;

    @NotBlank
    private String url;

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}
