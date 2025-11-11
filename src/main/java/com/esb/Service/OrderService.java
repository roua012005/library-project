package com.esb.Service;

import com.esb.Model.*;
import com.esb.Repository.BookRepository;
import com.esb.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private BookRepository bookRepository;

    public Order createOrder(Customer customer, Book book, int rentalDays) {
        if (book.getStatus() != BookStatus.AVAILABLE) {   // instance call, not static
            throw new RuntimeException("Book not available");
        }

        Order order = new Order();
        order.setCustomer(customer);
        order.setBook(book);
        order.setRentalDate(LocalDate.now());
        order.setReturnDate(LocalDate.now().plusDays(rentalDays));
        order.setOrderStatus(OrderStatus.PENDING);

        BigDecimal total = book.getPricePerDay().multiply(BigDecimal.valueOf(rentalDays));
        order.setTotalAmount(total);

        book.setStatus(BookStatus.RENTED);
        bookRepository.save(book);

        return orderRepository.save(order);
    }

    public Order completeOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderStatus(OrderStatus.COMPLETED);
        Book book = order.getBook();                // corrected getter
        if (book != null) {
            book.setStatus(BookStatus.AVAILABLE);
            bookRepository.save(book);
        }

        return orderRepository.save(order);
    }

    public Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public List<Order> obtainOrdersByStatus(OrderStatus status) {
        return orderRepository.findByOrderStatus(status);
    }

    }
