package com.playgames.gamesystem.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.playgames.gamesystem.dto.GameDto;
import com.playgames.gamesystem.services.GameService;

@RestController
@RequestMapping("/games")
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping
    public GameDto create(@RequestBody GameDto GameDto) {
        return gameService.create(GameDto);
    }

    @GetMapping
    public List<GameDto> findAll() {
        return gameService.findAll();
    }

    @GetMapping("/{id}")
    public GameDto findById(@PathVariable String id) {
        return gameService.findById(id);
    }

    @PutMapping("/{id}")
    public GameDto update(@PathVariable String id, @RequestBody GameDto GameDto) {
        return gameService.update(id, GameDto);
    }

    @DeleteMapping("/{id}")
    public boolean delete(@PathVariable String id) {
        return gameService.delete(id);
    }

}
