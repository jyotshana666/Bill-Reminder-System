package com.test.bill.system.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

import org.springframework.stereotype.Service;

import com.test.bill.system.Entity.BillEntity;
import com.test.bill.system.Repository.BillRepository;

@Service
public class BillService {

    private final BillRepository Repo;

    public BillService(BillRepository Repo) {
        this.Repo = Repo;
    }

    public List<BillEntity> getAllBills() {
        return Repo.findAll();
    }

    public BillEntity getBillById(Long id) {
        return Repo.findById(id).orElseThrow();
    }

    public BillEntity createBill(BillEntity bill) {
        return Repo.save(bill);
    }

    public BillEntity updateBill(Long id, BillEntity bill) {
        BillEntity bill1 = Repo.findById(id).orElseThrow();

        bill1.setDescription(bill.getDescription());
        bill1.setAmount(bill.getAmount());
        bill1.setDue_date(bill.getDue_date());
        bill1.setCategory(bill.getCategory());
        bill1.setRisk_level(bill.getRisk_level());

        return Repo.save(bill1);
    }

    public void calculateRiskLevels() {
        List<BillEntity> bills = Repo.findAll();
        LocalDate now = LocalDate.now();

        for (BillEntity bill : bills) {

            if (bill.getDue_date() == null) {
                bill.setRisk_level(1);
                continue;
            }

            LocalDate dueDate = bill.getDue_date();
            long days = ChronoUnit.DAYS.between(now, dueDate);

            if (bill.getAmount() > 1000 && days <= 3) {
                bill.setRisk_level(3); // High
            } else if (bill.getAmount() > 500 && days <= 7) {
                bill.setRisk_level(2); // Medium
            } else {
                bill.setRisk_level(1); // Low
            }
        }

        Repo.saveAll(bills);
    }

    public void deleteBill(Long id) {
        Repo.deleteById(id);
    }
}