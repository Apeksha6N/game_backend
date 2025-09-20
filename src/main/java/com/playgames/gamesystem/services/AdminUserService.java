package com.playgames.gamesystem.services;

import com.playgames.gamesystem.entities.AdminUser;
import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;
import com.playgames.gamesystem.repositories.AdminUserRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdminUserService {

    private static final Logger log = LoggerFactory.getLogger(AdminUserService.class);

    @Autowired
    private AdminUserRepository repo;

    public AdminUser create(AdminUser user) {
        log.info("Creating AdminUser: {}", user.getUsername());
        user.setId(null);  // Ensure new record
        validate(user);
        return repo.save(user);
    }

    public List<AdminUser> findAll() {
        log.info("Finding all AdminUsers");
        return repo.findAll();
    }

    public AdminUser findById(String id) {
        log.info("Finding AdminUser by ID: {}", id);
        Optional<AdminUser> optional = repo.findById(id);

        if (optional.isEmpty()) {
            log.error("AdminUser not found with ID: {}", id);
            throw new ResourceNotFoundException("AdminUser not found with id: " + id);
        }

        return optional.get();
    }

    public AdminUser update(String id, AdminUser user) {
        log.info("Updating AdminUser with ID: {}", id);
        Optional<AdminUser> optional = repo.findById(id);

        if (optional.isEmpty()) {
            log.error("Attempted to update non-existing AdminUser with ID: {}", id);
            throw new ResourceNotFoundException("AdminUser not found with id: " + id);
        }

        validate(user);
        AdminUser existing = optional.get();
        existing.setUsername(user.getUsername());
        existing.setPassword(user.getPassword());

        return repo.save(existing);
    }

    public boolean delete(String id) {
        log.info("Deleting AdminUser with ID: {}", id);
        Optional<AdminUser> optional = repo.findById(id);

        if (optional.isEmpty()) {
            log.error("Attempted to delete non-existing AdminUser with ID: {}", id);
            throw new ResourceNotFoundException("AdminUser not found with id: " + id);
        }

        repo.deleteById(id);
        return true;
    }

    private void validate(AdminUser user) {
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            log.error("Username is missing");
            throw new BusinessException("Username cannot be empty");
        }

        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            log.error("Password is missing");
            throw new BusinessException("Password cannot be empty");
        }

        if (user.getPassword().length() < 6) {
            log.error("Password too short for user: {}", user.getUsername());
            throw new BusinessException("Password must be at least 6 characters long");
        }
    }
}
