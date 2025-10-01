package com.analisis.inventario.controller;

import java.util.Date;

import org.springframework.boot.actuate.health.HealthEndpoint;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/inventario/health")
@RequiredArgsConstructor
public class HealthService {
    
    private final HealthEndpoint healthEndpoint;

    @GetMapping("/getStatus")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Hello World!");
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Servicio de inventario está funcionando correctamente - " + new Date());
    }

    @GetMapping("/checkHealth")
    public ResponseEntity<String> check() {
        String health = healthEndpoint.health().getStatus().getCode();
        return ResponseEntity.ok("{\"status\":\"" + health + "\"}");
    }
}
