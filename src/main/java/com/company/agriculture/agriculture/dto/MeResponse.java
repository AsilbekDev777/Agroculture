package com.company.agriculture.agriculture.dto;

public class MeResponse {
    private final Long id;
    private final String username;
    private final String role;

    public MeResponse(Long id, String username, String role) {
        this.id = id; this.username = username; this.role = role;
    }

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
}
