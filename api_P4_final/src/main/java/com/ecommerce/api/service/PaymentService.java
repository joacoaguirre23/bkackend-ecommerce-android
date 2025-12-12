package com.ecommerce.api.service;

import com.ecommerce.api.model.*;
import com.ecommerce.api.repository.OrderRepository;
import com.ecommerce.api.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;

    public PaymentService(PaymentRepository paymentRepository, OrderRepository orderRepository) {
        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    public Payment registerPayment(Long orderId, PaymentMethod method, String last4, Double amount) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        Payment payment = new Payment(
                method,
                PaymentStatus.APPROVED,
                amount,
                last4,
                LocalDateTime.now(),
                order
        );

        return paymentRepository.save(payment);
    }
}
