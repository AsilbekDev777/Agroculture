package com.company.agriculture.agriculture.service;

import com.company.agriculture.agriculture.dto.OrderCreateRequest;
import com.company.agriculture.agriculture.exception.NotFoundException;
import com.company.agriculture.agriculture.model.*;
import com.company.agriculture.agriculture.repository.OrderRepository;
import com.company.agriculture.agriculture.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public Order createOrder(UserAccount buyer, OrderCreateRequest req) {
        var order = new Order();
        order.setBuyer(buyer);
        order.setStatus(OrderStatus.NEW);

        for (var it : req.getItems()) {
            var product = productRepo.findById(it.getProductId())
                    .orElseThrow(() -> new NotFoundException("Product not found: " + it.getProductId()));

            if (product.getStock() < it.getQuantity()) {
                throw new IllegalArgumentException("Not enough stock for product: " + product.getId());
            }

            // stock decrease
            product.setStock(product.getStock() - it.getQuantity());
            productRepo.save(product);

            var oi = new OrderItem();
            oi.setOrder(order);
            oi.setProduct(product);
            oi.setQuantity(it.getQuantity());
            oi.setPriceAtPurchase(product.getPrice());
            order.getItems().add(oi);
        }

        return orderRepo.save(order);
    }
}
