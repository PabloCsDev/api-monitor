package com.pablo.apimonitor.controller;

import com.pablo.apimonitor.domain.MonitoredApi;
import com.pablo.apimonitor.dto.MonitoredApiRequest;
import com.pablo.apimonitor.service.MonitoredApiService;
import jakarta.validation.Valid;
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
    public MonitoredApi create(@Valid @RequestBody MonitoredApiRequest request) {
        return service.create(request);
    }

    @GetMapping
    public List<MonitoredApi> list() {
        return service.findAll();
    }
}
