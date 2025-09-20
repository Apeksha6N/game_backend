package com.playgames.gamesystem.repositories;

import java.util.List;

import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import com.playgames.gamesystem.entities.Recharge;

//RechargeRepository.java
//assuming you already have this interface
public interface RechargeRepository extends MongoRepository<Recharge, String> {
 // Because your Recharge entity uses ObjectId for id and memberId:
 List<Recharge> findByMemberId(ObjectId memberId);
}
