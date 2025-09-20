package com.playgames.gamesystem.services;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;


import com.playgames.gamesystem.entities.Game;
import com.playgames.gamesystem.exceptions.BusinessException;
import com.playgames.gamesystem.exceptions.ResourceNotFoundException;
import com.playgames.gamesystem.repositories.GameRepository;
import com.playgames.gamesystem.dto.GameDto;

@Service
public class GameService {

    private static final Logger log = LoggerFactory.getLogger(GameService.class);
    
    public GameDto toDTO(Game game) {
        return new GameDto(game.getId(), game.getName(), game.getDescription(), game.getPrice());
    }

    public Game toEntity(GameDto dto) {
        Game game = new Game();
        game.setId(dto.getId());
        game.setName(dto.getName());
        game.setDescription(dto.getDescription());
        game.setPrice(dto.getPrice());
        return game;
    }


    @Autowired
    private GameRepository repo;

    public GameDto create(GameDto dto) {
        log.info("Creating game: {}", dto.getName());
        Game game = toEntity(dto);
        game.setId(null);  // Ensure new record
        validate(game);
        game = repo.save(game);
        return toDTO(game);
    }

    public List<GameDto> findAll() {
        log.info("Fetching all games");
        return repo.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    public GameDto findById(String id) {
        log.info("Finding game by id: {}", id);
        Game game = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with id: " + id));
        return toDTO(game);
    }

    public GameDto update(String id, GameDto dto) {
        Game existingGame = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Game not found with id: " + id));

        existingGame.setName(dto.getName());
        existingGame.setDescription(dto.getDescription());
        existingGame.setPrice(dto.getPrice());

        validate(existingGame);
        existingGame = repo.save(existingGame);
        return toDTO(existingGame);
    }

    public boolean delete(String id) {
        if (!repo.existsById(id)) {
            log.error("Attempt to delete non-existing game with id: {}", id);
            throw new ResourceNotFoundException("Game not found with id: " + id);
        }
        log.info("Deleting game with id: {}", id);
        repo.deleteById(id);
        return true;
    }

    private void validate(Game game) {
        if (game.getPrice() < 0) {
            log.error("Validation failed: price cannot be negative");
            throw new BusinessException("Price cannot be negative");
        }
        if (game.getName() == null || game.getName().trim().isEmpty()) {
            log.error("Validation failed: game name cannot be empty");
            throw new BusinessException("Game name cannot be empty");
        }
    }
}
