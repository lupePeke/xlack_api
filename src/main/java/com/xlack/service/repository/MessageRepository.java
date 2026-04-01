package com.xlack.service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xlack.service.repository.model.Message;

@Repository
public interface MessageRepository extends JpaRepository<Message, String> {

    List<Message> findByParentMessageId(String parentId);
}



