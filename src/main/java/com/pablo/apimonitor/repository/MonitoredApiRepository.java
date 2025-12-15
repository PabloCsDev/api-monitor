package com.pablo.apimonitor.repository;

import com.pablo.apimonitor.domain.MonitoredApi;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitoredApiRepository extends JpaRepository<MonitoredApi, Long> {
}
