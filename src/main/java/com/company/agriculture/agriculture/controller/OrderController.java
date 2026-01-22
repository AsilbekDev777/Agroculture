package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.OrderCreateRequest;
import com.company.agriculture.agriculture.dto.OrderResponse;
import com.company.agriculture.agriculture.repository.OrderRepository;
import com.company.agriculture.agriculture.service.OrderService;
import com.company.agriculture.agriculture.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;
    private final OrderRepository orderRepo;
    private final UserService userService;

    public OrderController(OrderService orderService, OrderRepository orderRepo, UserService userService) {
        this.orderService = orderService;
        this.orderRepo = orderRepo;
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse create(@Valid @RequestBody OrderCreateRequest req, Authentication auth) {
        var buyer = userService.byUsername(auth.getName());
        var order = orderService.createOrder(buyer, req);

        var items = order.getItems().stream()
                .map(i -> new OrderResponse.Item(i.getProduct().getId(), i.getProduct().getName(), i.getQuantity(), i.getPriceAtPurchase()))
                .toList();

        return new OrderResponse(order.getId(), order.getStatus().name(), order.getCreatedAt(), items);
    }

    @GetMapping("/my")
    public List<OrderResponse> my(Authentication auth) {
        var buyer = userService.byUsername(auth.getName());
        return orderRepo.findAllByBuyerId(buyer.getId()).stream().map(o -> {
            var items = o.getItems().stream()
                    .map(i -> new OrderResponse.Item(i.getProduct().getId(), i.getProduct().getName(), i.getQuantity(), i.getPriceAtPurchase()))
                    .toList();
            return new OrderResponse(o.getId(), o.getStatus().name(), o.getCreatedAt(), items);
        }).toList();
    }
}
