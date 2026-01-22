package com.company.agriculture.agriculture.dto;

import jakarta.validation.constraints.Pattern;

public class UpdateUserRequest {
    private String password;

    @Pattern(regexp = "ROLE_USER|ROLE_FARMER|ROLE_ADMIN")
    private String role;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
