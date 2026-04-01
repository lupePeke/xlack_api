package com.xlack.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xlack.service.repository.model.Channel;

@Repository
public interface ChannelRepository extends JpaRepository<Channel, Long> {

}
