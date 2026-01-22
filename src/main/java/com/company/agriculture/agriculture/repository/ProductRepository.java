package com.company.agriculture.agriculture.repository;

import com.company.agriculture.agriculture.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findAllByFarmerId(Long farmerId);
}
