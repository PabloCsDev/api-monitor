package com.pablo.apimonitor.service;

import com.pablo.apimonitor.domain.ApiStatus;
import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.repository.ApiStatusRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class HealthCheckService {

    private final WebClient webClient;
    private final ApiStatusRepository statusRepository;

    public HealthCheckService(ApiStatusRepository statusRepository) {
        this.webClient = WebClient.create();
        this.statusRepository = statusRepository;
    }

    public void check(MonitoredApi api) {
        long start = System.currentTimeMillis();

        try {
            int statusCode = webClient
                    .get()
                    .uri(api.getUrl())
                    .retrieve()
                    .toBodilessEntity()
                    .block()
                    .getStatusCode()
                    .value();

            long time = System.currentTimeMillis() - start;

            ApiStatus status = new ApiStatus();
            status.setApi(api);
            status.setHttpStatus(statusCode);
            status.setUp(statusCode < 500);
            status.setResponseTimeMs(time);

            statusRepository.save(status);

        } catch (Exception e) {
            ApiStatus status = new ApiStatus();
            status.setApi(api);
            status.setHttpStatus(0);
            status.setUp(false);
            status.setResponseTimeMs(0);

            statusRepository.save(status);
        }
    }
}
