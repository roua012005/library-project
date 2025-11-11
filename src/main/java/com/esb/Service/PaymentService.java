package com.esb.Service;

import com.esb.Model.Order;
import com.esb.Model.Payment;
import com.esb.Model.PaymentStatus;     // THIS WAS MISSING
import com.esb.Repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;               // THIS WAS MISSING

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public Payment doPayment(Order order, BigDecimal amount) {
        if (order.getTotalAmount() == null || !order.getTotalAmount().equals(amount)) {
            throw new RuntimeException("Incorrect amount");
        }

        Payment payment = new Payment();
        payment.setOrder(order);
        payment.setAmount(amount);
        payment.setPaymentDate(LocalDate.now());
        payment.setPaymentStatus(PaymentStatus.PAID);

        return paymentRepository.save(payment);
    }
}