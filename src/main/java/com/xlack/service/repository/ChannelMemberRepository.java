package com.xlack.service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.xlack.service.repository.model.ChannelMember;

@Repository
public interface ChannelMemberRepository extends JpaRepository<ChannelMember, Long> {

    Boolean existsByUserIdAndChannelId(Long userId, String channerlId);
}
