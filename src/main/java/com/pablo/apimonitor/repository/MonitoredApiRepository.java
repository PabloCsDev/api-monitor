package com.pablo.apimonitor.repository;

import com.pablo.apimonitor.domain.MonitoredApi;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface MonitoredApiRepository extends JpaRepository<MonitoredApi, Long> {
    List<MonitoredApi> findByActiveTrue();
}
