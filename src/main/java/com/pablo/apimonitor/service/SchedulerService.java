package com.pablo.apimonitor.service;

import com.pablo.apimonitor.repository.MonitoredApiRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
public class SchedulerService {

    private final MonitoredApiRepository apiRepository;
    private final HealthCheckService healthCheckService;

    public SchedulerService(
            MonitoredApiRepository apiRepository,
            HealthCheckService healthCheckService
    ) {
        this.apiRepository = apiRepository;
        this.healthCheckService = healthCheckService;
    }

    @Scheduled(fixedRate = 60000)
    public void checkApis() {
        apiRepository.findAll()
                .stream()
                .filter(api -> api.isActive())
                .forEach(healthCheckService::check);
    }
}
