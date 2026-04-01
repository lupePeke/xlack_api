package com.xlack.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xlack.service.repository.model.Reaction;

@Repository
public interface ReactionRepository extends JpaRepository<Reaction, String> {
    boolean existsByMessageIdAndUserIdAndType(String messageId, String userId, String type);
}
