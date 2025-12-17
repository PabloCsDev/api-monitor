package com.pablo.apimonitor.service;

import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.repository.MonitoredApiRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ApiHealthCheckService {

    private final MonitoredApiRepository repository;
    private final WebClient webClient = WebClient.create();

    public ApiHealthCheckService(MonitoredApiRepository repository) {
        this.repository = repository;
    }

    @Scheduled(fixedDelay = 30000) // a cada 30s
    public void checkApis() {
        List<MonitoredApi> apis = repository.findByActiveTrue();

        for (MonitoredApi api : apis) {
            try {
                webClient.get()
                        .uri(api.getUrl())
                        .retrieve()
                        .toBodilessEntity()
                        .block();

                api.setOnline(true);
            } catch (Exception e) {
                api.setOnline(false);
            }

            api.setLastChecked(LocalDateTime.now());
            repository.save(api);
        }
    }
}
