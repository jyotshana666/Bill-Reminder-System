package com.test.bill.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.bill.system.Entity.UserEntity;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    
}
