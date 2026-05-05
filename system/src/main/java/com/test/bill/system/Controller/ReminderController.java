package com.test.bill.system.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.test.bill.system.Service.ReminderService;

@RestController
@RequestMapping("/api/reminders")

public class ReminderController {

    private final ReminderService service;

    public ReminderController(ReminderService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<String>> getReminders() {
        return ResponseEntity.ok(service.getReminders());
    }
}