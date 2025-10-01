package com.analisis.inventario.services;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.analisis.inventario.entities.Product;
import com.analisis.inventario.responses.ProductResponse;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class InventarioService {

    private List<Product> inventario = List.of(
            new Product(10, true, "cafe_americano"),
            new Product(0, false, "sandwich_mixto"),
            new Product(45, true, "jugo_natural"),
            new Product(100, true, "panini"));

    public ProductResponse getInventario() {

        return ProductResponse.builder()
                .products(inventario)
                .build();
    }

    public ProductResponse checkAvailability(String item) {
        List<Product> productosFiltrados = inventario.stream()
                .filter(product->product.getStock()==0)
                .filter(product -> product.getDescription().equalsIgnoreCase(item))
                .collect(Collectors.toList());
        if (productosFiltrados.isEmpty())
            return ProductResponse.builder()
                    .codeResponse(404)
                    .message("No hay producto suficiente")
                    .build();
        return ProductResponse.builder()
                .codeResponse(0)
                .message("Si hay stock")
                .products(productosFiltrados)
                .build();
    }
}
