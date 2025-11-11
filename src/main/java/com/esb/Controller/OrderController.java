package com.esb.Controller;

import com.esb.Model.*;
import com.esb.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private CustomerService customerService;
    @Autowired private BookService bookService;

    @PostMapping("/{customerId}/{bookId}/{days}")
    public Order createOrder(@PathVariable Long customerId,
                             @PathVariable Long bookId,
                             @PathVariable int days) {
        Customer customer = customerService.findCustomerById(customerId);
        Book book = bookService.findBookById(bookId);
        return orderService.createOrder(customer, book, days);
    }

    @PutMapping("/{orderId}/complete")
    public Order completeOrder(@PathVariable Long orderId) {
        return orderService.completeOrder(orderId);
    }

    @GetMapping("/status/{status}")
    public List<Order> getOrdersByStatus(@PathVariable String status) {
        OrderStatus orderStatus = OrderStatus.valueOf(status.toUpperCase());
        return orderService.obtainOrdersByStatus(orderStatus);
    }
}
