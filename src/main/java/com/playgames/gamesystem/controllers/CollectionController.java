package com.playgames.gamesystem.controllers;

import com.playgames.gamesystem.entities.Collection;
import com.playgames.gamesystem.services.CollectionService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/collections")
public class CollectionController {

    @Autowired
    private CollectionService service;

    @PostMapping
    public Collection create(@RequestBody Collection collection) {
        return service.create(collection);
    }

    @GetMapping
    public List<Collection> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Collection findById(@PathVariable String id) {
        return service.findById(id);
    }

    @PutMapping("/{id}")
    public Collection update(@PathVariable String id, @RequestBody Collection collection) {
        return service.update(id, collection);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return service.delete(id);
    }
}
