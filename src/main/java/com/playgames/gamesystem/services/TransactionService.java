/*package com.playgames.gamesystem.services;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;

@Service
public class TransactionService {
    private static final Logger log = LoggerFactory.getLogger(TransactionService.class);

    @Autowired
    private TransactionRepository repo;

    public Transaction create(Transaction transaction) {
        log.info("Creating transaction for member: {}", transaction.getMemberId());
        transaction.setId(null);
        validate(transaction);
        return repo.save(transaction);
    }

    public List<Transaction> findAll() {
        log.info("Fetching all transactions");
        return repo.findAll();
    }

    public Transaction findById(String id) {
        log.info("Finding transaction by id: {}", id);
        Optional<Transaction> transaction = repo.findById(id);
        if (transaction.isEmpty()) {
            log.error("Transaction not found with id: {}", id);
            throw new ResourceNotFoundException("Transaction not found: " + id);
        }
        return transaction.get();
    }

    public Transaction update(String id, Transaction transaction) {
        Optional<Transaction> existingOpt = repo.findById(id);
        if (existingOpt.isEmpty()) {
            log.error("Attempted to update non-existing transaction id: {}", id);
            throw new ResourceNotFoundException("Transaction not found: " + id);
        }

        Transaction existingTransaction = existingOpt.get();
        existingTransaction.setMemberId(transaction.getMemberId());
        existingTransaction.setGameId(transaction.getGameId());
        existingTransaction.setAmount(transaction.getAmount());
        existingTransaction.setDateTime(transaction.getDateTime());

        validate(existingTransaction);
        log.info("Updating transaction with id: {}", id);
        return repo.save(existingTransaction);
    }

    public boolean delete(String id) {
        Optional<Transaction> existingOpt = repo.findById(id);
        if (existingOpt.isEmpty()) {
            log.error("Attempted to delete non-existing transaction id: {}", id);
            throw new ResourceNotFoundException("Transaction not found: " + id);
        }
        log.info("Deleting transaction with id: {}", id);
        repo.deleteById(id);
        return true;
    }

    private void validate(Transaction transaction) {
        if (transaction.getAmount() < 0) {
            log.error("Amount cannot be negative");
            throw new BusinessException("Amount cannot be negative");
        }
        if (transaction.getMemberId() == null || transaction.getMemberId().trim().isEmpty()) {
            log.error("MemberId cannot be empty");
            throw new BusinessException("MemberId cannot be empty");
        }
        // Add other validations as needed (e.g. dateTime not null)
    }
}*/
