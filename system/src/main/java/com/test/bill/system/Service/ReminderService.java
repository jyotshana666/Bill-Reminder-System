package com.test.bill.system.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.test.bill.system.Entity.BillEntity;
import com.test.bill.system.Repository.BillRepository;

@Service
public class ReminderService {

    private final BillRepository billRepo;

    public ReminderService(BillRepository billRepo) {
        this.billRepo = billRepo;
    }

    public List<String> getReminders() {

        List<BillEntity> bills = billRepo.findAll();
        LocalDate today = LocalDate.now();

        List<String> reminders = new ArrayList<>();

        for (BillEntity bill : bills) {

            if (bill.getDue_date() == null) continue;

            LocalDate dueDate = bill.getDue_date();
            long days = ChronoUnit.DAYS.between(today, dueDate);

            if (days < 0) {
                reminders.add("⚠️ Bill overdue! Pay immediately: " + bill.getDescription());
            } else if (days <= 3) {
                reminders.add("🔥 URGENT: " + bill.getDescription() + " due in " + days + " days.");
            } else if (days <= 7) {
                reminders.add("⚠️ High Priority: " + bill.getDescription() + " due in " + days + " days.");
            } else {
                reminders.add("ℹ️ Upcoming: " + bill.getDescription() + " due in " + days + " days.");
            }
        }

        return reminders;
    }
}