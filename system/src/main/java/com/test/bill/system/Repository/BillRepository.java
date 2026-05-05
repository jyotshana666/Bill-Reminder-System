package com.test.bill.system.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.bill.system.Entity.BillEntity;

public interface BillRepository extends JpaRepository<BillEntity, Long> {
    
}
