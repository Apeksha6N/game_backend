package com.playgames.gamesystem.controllers;

import com.playgames.gamesystem.entities.Transaction;
import com.playgames.gamesystem.repositories.TransactionRepository;

import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionRepository repo;

    // ✅ Create a transaction
    @PostMapping
    public ResponseEntity<Transaction> create(@RequestBody Transaction transaction) {
        transaction.setId(null); // Ensure MongoDB generates ID
        Transaction saved = repo.save(transaction);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get all transactions
    @GetMapping
    public List<Transaction> findAll() {
        return repo.findAll();
    }

    // ✅ Get transaction by ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> findById(@PathVariable String id) {
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); // Invalid ID format
        }

        return repo.findById(objectId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Update transaction
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> update(@PathVariable String id, @RequestBody Transaction updatedTransaction) {
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }

        return repo.findById(objectId)
                .map(existing -> {
                    existing.setMemberId(updatedTransaction.getMemberId());
                    existing.setGameId(updatedTransaction.getGameId());
                    existing.setAmount(updatedTransaction.getAmount());
                    existing.setDateTime(updatedTransaction.getDateTime());
                    Transaction saved = repo.save(existing);
                    return ResponseEntity.ok(saved);
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // ✅ Delete transaction
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }

        if (!repo.existsById(objectId)) {
            return ResponseEntity.notFound().build();
        }

        repo.deleteById(objectId);
        return ResponseEntity.noContent().build();
    }
}
