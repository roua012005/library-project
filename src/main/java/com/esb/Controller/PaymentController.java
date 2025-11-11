package com.esb.Controller;

import com.esb.Model.Order;
import com.esb.Model.Payment;
import com.esb.Service.OrderService;
import com.esb.Service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired private PaymentService paymentService;
    @Autowired private OrderService orderService;

    @PostMapping("/{orderId}")
    public Payment payOrder(@PathVariable Long orderId,
                            @RequestParam BigDecimal amount) {
        Order order = orderService.findOrderById(orderId);
        return paymentService.doPayment(order, amount);
    }
}
