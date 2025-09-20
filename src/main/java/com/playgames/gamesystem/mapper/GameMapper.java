package com.playgames.gamesystem.mapper;

import com.playgames.gamesystem.dto.GameDto;
import com.playgames.gamesystem.entities.Game;

public class GameMapper {
    public static GameDto toDto(Game game) {
        GameDto dto = new GameDto();
        dto.setId(game.getId());
        dto.setName(game.getName());
        dto.setPrice(game.getPrice());
        dto.setDescription(game.getDescription());
        return dto;
    }
}