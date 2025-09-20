package com.playgames.gamesystem.controllers;

import com.playgames.gamesystem.entities.Recharge;
import com.playgames.gamesystem.services.RechargeService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recharges")
public class RechargeController {

    @Autowired
    private RechargeService rechargeService;

    @PostMapping
    public Recharge create(@RequestBody Recharge recharge) {
        return rechargeService.create(recharge);  // ✅ Not repo.save!
    }
    @GetMapping
    public List<Recharge> findAll() {
        return rechargeService.findAll();
    }

    @GetMapping("/{id}")
    public Recharge findById(@PathVariable String id) {
        return rechargeService.findById(id);
    }

    @PutMapping("/{id}")
    public Recharge update(@PathVariable String id, @RequestBody Recharge recharge) {
        return rechargeService.update(id, recharge);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return rechargeService.delete(id);
    }
}
