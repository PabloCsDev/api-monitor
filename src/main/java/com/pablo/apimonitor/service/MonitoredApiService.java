package com.pablo.apimonitor.service;

import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.dto.MonitoredApiRequest;
import com.pablo.apimonitor.repository.MonitoredApiRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MonitoredApiService {

    private final MonitoredApiRepository repository;

    public MonitoredApiService(MonitoredApiRepository repository) {
        this.repository = repository;
    }

    public MonitoredApi create(MonitoredApiRequest request) {
        MonitoredApi api = new MonitoredApi();
        api.setName(request.getName());
        api.setUrl(request.getUrl());
        api.setActive(true);

        return repository.save(api);
    }

    public List<MonitoredApi> findAll() {
        return repository.findAll();
    }
}
