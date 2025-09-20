package com.playgames.gamesystem.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.playgames.gamesystem.entities.Game;

public interface GameRepository extends MongoRepository<Game, String> {
	
}