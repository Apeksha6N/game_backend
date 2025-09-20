package com.playgames.gamesystem.repositories;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.playgames.gamesystem.entities.AdminUser;

public interface AdminUserRepository extends MongoRepository<AdminUser, String> {
}
