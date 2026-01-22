package com.company.agriculture.agriculture.controller;

import com.company.agriculture.agriculture.dto.*;
import com.company.agriculture.agriculture.service.AuthService;
import com.company.agriculture.agriculture.service.UserService;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final UserService userService;

    public AuthController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest req) {
        String token = authService.login(req.getUsername(), req.getPassword());
        return new LoginResponse(token);
    }

    @GetMapping("/me")
    public MeResponse me(Authentication auth) {
        var u = userService.byUsername(auth.getName());
        return new MeResponse(u.getId(), u.getUsername(), u.getRole().name());
    }
}
