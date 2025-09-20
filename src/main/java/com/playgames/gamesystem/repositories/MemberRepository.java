package com.playgames.gamesystem.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.playgames.gamesystem.entities.Member;
import java.util.Optional;

//MemberRepository.java
public interface MemberRepository extends MongoRepository<Member, String> {
 Optional<Member> findByPhone(String phone);
}

