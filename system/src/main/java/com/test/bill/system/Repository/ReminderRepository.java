package com.test.bill.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.bill.system.Entity.ReminderEntity;

public interface ReminderRepository extends JpaRepository<ReminderEntity, Long> {
    
}