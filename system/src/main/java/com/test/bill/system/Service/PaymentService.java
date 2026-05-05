package com.test.bill.system.Service;

import java.time.LocalDate;
import java.util.Map;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;

import com.test.bill.system.Entity.PaymentEntity;
import com.test.bill.system.Repository.PaymentRepository;

@Service
public class PaymentService {
    private final PaymentRepository Repo;

    public PaymentService(PaymentRepository Repo) {
        this.Repo = Repo;
    } 

    public List<PaymentEntity> getAllPayments() {
        return Repo.findAll();
    }

    public PaymentEntity getPaymentById(Long id) {
        return Repo.findById(id).orElseThrow();
    }

    public PaymentEntity createPayment(PaymentEntity payment) {
        return Repo.save(payment);
    }

    public PaymentEntity updatePayment(Long id, PaymentEntity payment) {
        PaymentEntity payment1 = Repo.findById(id).orElseThrow();

        payment1.setPayment_amount(payment.getPayment_amount());
        payment1.setPayment_date(payment.getPayment_date());
        payment1.setPayment_type(payment.getPayment_type());
        return Repo.save(payment1);

    }

    public void deletePayment(Long id) {
        Repo.deleteById(id);
    }

    public Map<Long, Integer> getLatePaymentFrequencyPerUser() {
    List<PaymentEntity> payments = Repo.findAll();

    Map<Long, Integer> lateCountMap = new HashMap<>();

    for (PaymentEntity payment : payments) {

        // Safety checks
        if (payment.getBill() == null || payment.getBill().getUser() == null) {
            continue;
        }

        LocalDate paymentDate = payment.getPayment_date();
        LocalDate dueDate = payment.getBill().getDue_date();

        if (paymentDate.isAfter(dueDate)) {
            Long userId = payment.getBill().getUser().getUser_id();

            lateCountMap.put(
                userId,
                lateCountMap.getOrDefault(userId, 0) + 1
            );
        }
    }

    return lateCountMap;
}
}
