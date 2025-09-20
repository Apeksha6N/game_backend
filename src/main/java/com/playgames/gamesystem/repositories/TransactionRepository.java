package com.playgames.gamesystem.repositories;

import com.playgames.gamesystem.entities.Transaction;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface TransactionRepository extends MongoRepository<Transaction, ObjectId> {
    List<Transaction> findByMemberId(ObjectId memberId);
}
