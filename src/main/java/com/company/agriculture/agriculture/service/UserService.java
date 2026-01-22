package com.company.agriculture.agriculture.service;

import com.company.agriculture.agriculture.dto.CreateUserRequest;
import com.company.agriculture.agriculture.dto.UpdateUserRequest;
import com.company.agriculture.agriculture.exception.NotFoundException;
import com.company.agriculture.agriculture.model.UserAccount;
import com.company.agriculture.agriculture.model.UserRole;
import com.company.agriculture.agriculture.repository.UserAccountRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserAccountRepository repo;
    private final PasswordEncoder encoder;

    public UserService(UserAccountRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public List<UserAccount> list() { return repo.findAll(); }

    public UserAccount get(Long id) {
        return repo.findById(id).orElseThrow(() -> new NotFoundException("User not found: " + id));
    }

    public UserAccount create(CreateUserRequest req) {
        if (repo.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }
        var u = new UserAccount();
        u.setUsername(req.getUsername());
        u.setPasswordHash(encoder.encode(req.getPassword()));
        u.setRole(UserRole.valueOf(req.getRole()));
        return repo.save(u);
    }

    public UserAccount update(Long id, UpdateUserRequest req) {
        var u = get(id);
        if (req.getPassword() != null && !req.getPassword().isBlank()) {
            u.setPasswordHash(encoder.encode(req.getPassword()));
        }
        if (req.getRole() != null && !req.getRole().isBlank()) {
            u.setRole(UserRole.valueOf(req.getRole()));
        }
        return repo.save(u);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) throw new NotFoundException("User not found: " + id);
        repo.deleteById(id);
    }

    public UserAccount byUsername(String username) {
        return repo.findByUsername(username).orElseThrow(() -> new NotFoundException("User not found: " + username));
    }
}
