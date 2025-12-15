package com.pablo.apimonitor.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Endpoint {

    @GetMapping("/")
    public String home() {
        return "API Monitor está rodando 🚀";
    }
}
