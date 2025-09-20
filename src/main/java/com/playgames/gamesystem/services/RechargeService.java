package com.playgames.gamesystem.services;

import java.util.List;
import java.util.Optional;

import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;
import com.playgames.gamesystem.entities.Recharge;
import com.playgames.gamesystem.repositories.RechargeRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RechargeService {

    private static final Logger log = LoggerFactory.getLogger(RechargeService.class);

    @Autowired
    private RechargeRepository rechargeRepository;

    public Recharge create(Recharge recharge) {
        log.info("Creating recharge for member: {}", recharge.getMemberId());
        recharge.setId(null); // let MongoDB generate the ID
        validate(recharge);
        return rechargeRepository.save(recharge);
    }

    public List<Recharge> findAll() {
        log.info("Fetching all recharges");
        return rechargeRepository.findAll();
    }

    public Recharge findById(String id) {
        log.info("Fetching recharge by id: {}", id);
        return rechargeRepository.findById(id)
            .orElseThrow(() -> {
                log.error("Recharge not found with id: {}", id);
                return new ResourceNotFoundException("Recharge not found with id: " + id);
            });
    }

    public Recharge update(String id, Recharge recharge) {
        log.info("Updating recharge with id: {}", id);

        Recharge existing = rechargeRepository.findById(id)
            .orElseThrow(() -> {
                log.error("Recharge not found with id: {}", id);
                return new ResourceNotFoundException("Recharge not found with id: " + id);
            });

        validate(recharge);

        existing.setAmount(recharge.getAmount());
        existing.setDateTime(recharge.getDateTime());
        existing.setMemberId(recharge.getMemberId());

        return rechargeRepository.save(existing);
    }

    public boolean delete(String id) {
        log.info("Deleting recharge with id: {}", id);
        Recharge existing = rechargeRepository.findById(id)
            .orElseThrow(() -> {
                log.error("Recharge not found with id: {}", id);
                return new ResourceNotFoundException("Recharge not found with id: " + id);
            });

        rechargeRepository.delete(existing);
        return true;
    }

    private void validate(Recharge recharge) {
        if (recharge.getAmount() <= 0) {
            log.error("Recharge amount must be positive: {}", recharge.getAmount());
            throw new BusinessException("Recharge amount must be positive");
        }

        if (recharge.getMemberId() == null) {
            log.error("Member ID cannot be null");
            throw new BusinessException("Member ID cannot be null");
        }

        if (recharge.getDateTime() == null) {
            log.error("DateTime cannot be null");
            throw new BusinessException("Recharge date/time cannot be null");
        }
    }
}
