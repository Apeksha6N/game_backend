package com.playgames.gamesystem.services;

import com.playgames.gamesystem.entities.Collection;
import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;
import com.playgames.gamesystem.repositories.CollectionRepository;

import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CollectionService {
    private static final Logger log = LoggerFactory.getLogger(CollectionService.class);

    @Autowired
    private CollectionRepository repo;

    public Collection create(Collection collection) {
        log.info("Creating collection with amount: {}", collection.getAmount());
        collection.setId(null); // Let MongoDB auto-generate ID
        validate(collection);
        return repo.save(collection);
    }

    public List<Collection> findAll() {
        log.info("Fetching all collections");
        return repo.findAll();
    }

    public Collection findById(String id) {
        ObjectId objectId = parseObjectId(id);
        return repo.findById(objectId)
                .orElseThrow(() -> {
                    log.error("Collection not found with id: {}", id);
                    return new ResourceNotFoundException("Collection not found: " + id);
                });
    }

    public Collection update(String id, Collection collection) {
        ObjectId objectId = parseObjectId(id);

        Collection existing = repo.findById(objectId)
                .orElseThrow(() -> {
                    log.error("Collection not found for update: {}", id);
                    return new ResourceNotFoundException("Collection not found: " + id);
                });

        existing.setAmount(collection.getAmount());
        existing.setDate(collection.getDate());

        validate(existing);
        return repo.save(existing);
    }

    public boolean delete(String id) {
        ObjectId objectId = parseObjectId(id);

        if (!repo.existsById(objectId)) {
            log.error("Attempted to delete non-existing collection: {}", id);
            throw new ResourceNotFoundException("Collection not found: " + id);
        }

        repo.deleteById(objectId);
        return true;
    }

    private ObjectId parseObjectId(String id) {
        try {
            return new ObjectId(id);
        } catch (IllegalArgumentException ex) {
            log.error("Invalid ObjectId format: {}", id);
            throw new BusinessException("Invalid ID format: " + id);
        }
    }

    private void validate(Collection collection) {
        if (collection.getAmount() < 0) {
            log.error("Amount cannot be negative: {}", collection.getAmount());
            throw new BusinessException("Amount cannot be negative");
        }
        if (collection.getDate() == null) {
            log.error("Date cannot be null");
            throw new BusinessException("Date cannot be null");
        }
    }
}
