package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.ProductResponse; // NEW
import com.company.agriculture.agriculture.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProductResponse> list() { // NEW
        return service.list().stream().map(p ->
                new ProductResponse(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice(),
                        p.getStock(),
                        p.getFarmer().getId(),          // NEW
                        p.getFarmer().getUsername()     // NEW
                )
        ).toList();
    }

    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable Long id) { // NEW
        var p = service.get(id);
        return new ProductResponse(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getStock(),
                p.getFarmer().getId(),          // NEW
                p.getFarmer().getUsername()     // NEW
        );
    }
}
