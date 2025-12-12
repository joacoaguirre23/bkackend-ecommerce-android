package com.ecommerce.api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private Double amount;

    private String last4;

    private LocalDateTime date;

    // Relación OneToOne con Order
    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;

    public Payment() {}

    public Payment(PaymentMethod method, PaymentStatus status, Double amount, String last4, LocalDateTime date, Order order) {
        this.method = method;
        this.status = status;
        this.amount = amount;
        this.last4 = last4;
        this.date = date;
        this.order = order;
    }

    // ===== GETTERS & SETTERS =====
    public Long getId() { return id; }
    public PaymentMethod getMethod() { return method; }
    public PaymentStatus getStatus() { return status; }
    public Double getAmount() { return amount; }
    public String getLast4() { return last4; }
    public LocalDateTime getDate() { return date; }
    public Order getOrder() { return order; }

    public void setMethod(PaymentMethod method) { this.method = method; }
    public void setStatus(PaymentStatus status) { this.status = status; }
    public void setAmount(Double amount) { this.amount = amount; }
    public void setLast4(String last4) { this.last4 = last4; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setOrder(Order order) { this.order = order; }
}
