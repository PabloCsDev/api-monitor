package com.pablo.apimonitor.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "api_status")
public class ApiStatus {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "api_id", nullable = false)
    private MonitoredApi api;

    private int httpStatus;
    private boolean up;
    private long responseTimeMs;

    private LocalDateTime checkedAt = LocalDateTime.now();

    // getters e setters
    public Long getId() { return id; }
    public MonitoredApi getApi() { return api; }
    public int getHttpStatus() { return httpStatus; }
    public boolean isUp() { return up; }
    public long getResponseTimeMs() { return responseTimeMs; }
    public LocalDateTime getCheckedAt() { return checkedAt; }

    public void setApi(MonitoredApi api) { this.api = api; }
    public void setHttpStatus(int httpStatus) { this.httpStatus = httpStatus; }
    public void setUp(boolean up) { this.up = up; }
    public void setResponseTimeMs(long responseTimeMs) { this.responseTimeMs = responseTimeMs; }
}
