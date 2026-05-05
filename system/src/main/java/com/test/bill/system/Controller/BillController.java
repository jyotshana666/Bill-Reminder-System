package com.test.bill.system.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.test.bill.system.Entity.BillEntity;
import com.test.bill.system.Service.BillService;

@RestController
@RequestMapping("/api/bills")
public class BillController {

    private final BillService service;

    public BillController(BillService service) {
        this.service = service;
    }
    @GetMapping
    public ResponseEntity<List<BillEntity>> getAllBills() {
        return ResponseEntity.ok(service.getAllBills());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BillEntity> getBillById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getBillById(id));
    }

    @PostMapping
    public ResponseEntity<BillEntity> createBill(@RequestBody BillEntity bill) {
        return ResponseEntity.ok(service.createBill(bill));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BillEntity> updateBill(
            @PathVariable Long id,
            @RequestBody BillEntity bill) {

        return ResponseEntity.ok(service.updateBill(id, bill));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBill(@PathVariable Long id) {
        service.deleteBill(id);
        return ResponseEntity.ok("Bill deleted successfully");
    }

    @PutMapping("/calculate-risk")
    public ResponseEntity<String> calculateRiskLevels() {
        service.calculateRiskLevels();
        return ResponseEntity.ok("Risk levels calculated successfully");
    }
}