package com.test.bill.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.bill.system.Entity.PaymentEntity;

public interface PaymentRepository extends JpaRepository<PaymentEntity, Long> {
    
}