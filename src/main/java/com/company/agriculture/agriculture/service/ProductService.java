package com.company.agriculture.agriculture.service;

import com.company.agriculture.agriculture.dto.ProductCreateRequest;
import com.company.agriculture.agriculture.dto.ProductUpdateRequest;
import com.company.agriculture.agriculture.exception.NotFoundException;
import com.company.agriculture.agriculture.model.Product;
import com.company.agriculture.agriculture.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repo;

    public ProductService(ProductRepository repo) { this.repo = repo; }

    // public browse
    public List<Product> list() { return repo.findAll(); }

    public Product get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("Product not found: " + id));
    }

    // NEW: farmer productlari
    public List<Product> listMyProducts(Long farmerId) {
        return repo.findAllByFarmerId(farmerId);
    }

    // NEW: faqat FARMER controller ishlatadi (ADMIN bloklangan)
    public Product createAsFarmer(ProductCreateRequest req, com.company.agriculture.agriculture.model.UserAccount farmer) {
        var p = new Product();
        p.setName(req.getName());
        p.setDescription(req.getDescription());
        p.setPrice(req.getPrice());
        p.setStock(req.getStock());
        p.setFarmer(farmer);
        return repo.save(p);
    }

    // NEW: faqat o‘ziniki
    public Product updateMyProduct(Long id, Long farmerId, ProductUpdateRequest req) {
        var p = get(id);
        if (!p.getFarmer().getId().equals(farmerId)) {
            throw new IllegalArgumentException("You can update only your products");
        }
        if (req.getName() != null) p.setName(req.getName());
        if (req.getDescription() != null) p.setDescription(req.getDescription());
        if (req.getPrice() != null) p.setPrice(req.getPrice());
        if (req.getStock() != null) p.setStock(req.getStock());
        return repo.save(p);
    }

    public void deleteMyProduct(Long id, Long farmerId) {
        var p = get(id);
        if (!p.getFarmer().getId().equals(farmerId)) {
            throw new IllegalArgumentException("You can delete only your products");
        }
        repo.deleteById(id);
    }
}
