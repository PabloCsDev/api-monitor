package com.pablo.apimonitor.service;

import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.repository.MonitoredApiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonitoredApiService {

    private final MonitoredApiRepository repository;

    public MonitoredApiService(MonitoredApiRepository repository) {
        this.repository = repository;
    }

    public MonitoredApi create(MonitoredApi api) {
        return repository.save(api);
    }

    public List<MonitoredApi> findAll() {
        return repository.findAll();
    }
}
