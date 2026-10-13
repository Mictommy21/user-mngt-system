package com.dailycodebuffer.user_mngt_system.repository;

import com.dailycodebuffer.user_mngt_system.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {
}
