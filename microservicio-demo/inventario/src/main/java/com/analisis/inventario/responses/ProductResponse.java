package com.analisis.inventario.responses;

import java.util.List;

import com.analisis.inventario.entities.Product;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ProductResponse {
    private List<Product> products;
    private int codeResponse;
    private String message;
}
