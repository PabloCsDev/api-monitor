package com.pablo.apimonitor.controller;

import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.repository.MonitoredApiRepository;
import com.pablo.apimonitor.service.MonitoredApiService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/apis")
public class MonitoredApiController {

    private final MonitoredApiService service;

    public MonitoredApiController(MonitoredApiService service) {
        this.service = service;
    }

    @PostMapping
    public MonitoredApi create(@RequestBody MonitoredApi api) {
        return service.create(api);
    }

    @GetMapping
    public List<MonitoredApi> list() {
        return service.findAll();
    }
}