package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.*;
import com.company.agriculture.agriculture.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    private final UserService userService;

    public AdminUserController(UserService userService) { this.userService = userService; }

    @GetMapping
    public List<UserResponse> list() {
        return userService.list().stream()
                .map(u -> new UserResponse(u.getId(), u.getUsername(), u.getRole().name()))
                .toList();
    }

    @PostMapping
    public UserResponse create(@Valid @RequestBody CreateUserRequest req) {
        var u = userService.create(req);
        return new UserResponse(u.getId(), u.getUsername(), u.getRole().name());
    }

    @PutMapping("/{id}")
    public UserResponse update(@PathVariable Long id, @Valid @RequestBody UpdateUserRequest req) {
        var u = userService.update(id, req);
        return new UserResponse(u.getId(), u.getUsername(), u.getRole().name());
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }
}
