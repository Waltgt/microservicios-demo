package com.analisis.inventario.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.condition.ProducesRequestCondition;

import com.analisis.inventario.entities.Product;
import com.analisis.inventario.responses.ProductResponse;
import com.analisis.inventario.services.InventarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/stock")
@RequiredArgsConstructor
public class InventarioController {

    private final InventarioService inventarioService;

    @GetMapping("/getStock")
    public Map<String, Product> getInventario() {
        return inventarioService.getInventario();
    }

    @GetMapping("/checkAvailability")
    public ResponseEntity<Map<String, Object>> checkAvailability(
        @RequestParam String item
    ) {
        ProductResponse response = inventarioService.checkAvailability(item);
        if (value == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        return ResponseEntity.ok(product);
    }

}
