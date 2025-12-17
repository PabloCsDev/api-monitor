package com.pablo.apimonitor.domain;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "monitored_apis")
public class MonitoredApi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String url;

    @Column(nullable = false)
    private boolean active = true;

    // 🔽 ADICIONE AQUI 🔽
    private Boolean online;

    private LocalDateTime lastChecked;

    private LocalDateTime createdAt = LocalDateTime.now();

    // getters e setters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }

    public boolean isActive() {
        return active;
    }

    public Boolean getOnline() {
        return online;
    }

    public LocalDateTime getLastChecked() {
        return lastChecked;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setOnline(Boolean online) {
        this.online = online;
    }

    public void setLastChecked(LocalDateTime lastChecked) {
        this.lastChecked = lastChecked;
    }
}
