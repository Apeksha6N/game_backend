package com.playgames.gamesystem.repositories;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import com.playgames.gamesystem.entities.Collection;

public interface CollectionRepository extends MongoRepository<Collection, ObjectId> {
}
