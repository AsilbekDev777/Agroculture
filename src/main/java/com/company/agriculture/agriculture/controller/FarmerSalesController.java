package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.FarmerSaleResponse;
import com.company.agriculture.agriculture.repository.OrderItemRepository;
import com.company.agriculture.agriculture.service.UserService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farmer/sales")
public class FarmerSalesController {

    private final OrderItemRepository orderItemRepo;
    private final UserService userService;

    public FarmerSalesController(OrderItemRepository orderItemRepo, UserService userService) {
        this.orderItemRepo = orderItemRepo;
        this.userService = userService;
    }

    @GetMapping
    public List<FarmerSaleResponse> sales(Authentication auth) {
        var farmer = userService.byUsername(auth.getName());
        var items = orderItemRepo.findAllSoldItemsByFarmerId(farmer.getId());

        return items.stream().map(oi -> new FarmerSaleResponse(
                oi.getOrder().getId(),
                oi.getOrder().getBuyer().getUsername(),
                oi.getProduct().getId(),
                oi.getProduct().getName(),
                oi.getQuantity(),
                oi.getPriceAtPurchase(),
                oi.getOrder().getCreatedAt(),
                oi.getOrder().getStatus().name()
        )).toList();
    }
}
