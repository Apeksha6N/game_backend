package com.playgames.gamesystem.controllers;

import com.playgames.gamesystem.entities.AdminUser;
import com.playgames.gamesystem.services.AdminUserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin_users")
public class AdminUserController {

    @Autowired
    private AdminUserService adminUserService;

    @PostMapping
    public AdminUser create(@RequestBody AdminUser user) {
        return adminUserService.create(user);
    }

    @GetMapping
    public List<AdminUser> findAll() {
        return adminUserService.findAll();
    }

    @GetMapping("/{id}")
    public AdminUser findById(@PathVariable String id) {
        return adminUserService.findById(id);
    }

    @PutMapping("/{id}")
    public AdminUser update(@PathVariable String id, @RequestBody AdminUser user) {
        return adminUserService.update(id, user);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return adminUserService.delete(id);
    }
}
