package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.ProductCreateRequest;
import com.company.agriculture.agriculture.dto.ProductUpdateRequest;
import com.company.agriculture.agriculture.model.Product;
import com.company.agriculture.agriculture.service.ProductService;
import com.company.agriculture.agriculture.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmer/products")
public class FarmerProductController {

    private final ProductService productService;
    private final UserService userService;

    public FarmerProductController(ProductService productService, UserService userService) {
        this.productService = productService;
        this.userService = userService;
    }

    @GetMapping
    public List<Product> myProducts(Authentication auth) {
        var farmer = userService.byUsername(auth.getName());
        return productService.listMyProducts(farmer.getId());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Product create(@Valid @RequestBody ProductCreateRequest req, Authentication auth) {
        var farmer = userService.byUsername(auth.getName());
        return productService.createAsFarmer(req, farmer);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @Valid @RequestBody ProductUpdateRequest req, Authentication auth) {
        var farmer = userService.byUsername(auth.getName());
        return productService.updateMyProduct(id, farmer.getId(), req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication auth) {
        var farmer = userService.byUsername(auth.getName());
        productService.deleteMyProduct(id, farmer.getId());
    }
}
