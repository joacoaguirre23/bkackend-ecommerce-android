package com.ecommerce.api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
@Table(name = "orders")   // Nombre correcto para tabla pedidos
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderNumber;

    private LocalDateTime date;

    //private String status;
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Double total;

    @Column(length = 4)
    private String last4;   // Últimos 4 dígitos tarjeta

    // Relación con Usuario
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    // Relación con detalles
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JsonManagedReference
    private List<OrderItem> items;

    // Relación con pago/Payment
    @OneToOne(mappedBy = "order", cascade = CascadeType.ALL)
    private Payment payment;

    public Order() {}

    public Order(String orderNumber, LocalDateTime date, OrderStatus status, Double total, String last4, Usuario usuario) {
        this.orderNumber = orderNumber;
        this.date = date;
        this.status = status;
        this.total = total;
        this.last4 = last4;
        this.usuario = usuario;
    }

    // Getters y Setters
    public Payment getPayment() { return payment; }
    public void setPayment(Payment payment) { this.payment = payment; }

    public Long getId() { return id; }
    public String getOrderNumber() { return orderNumber; }
    public LocalDateTime getDate() { return date; }
    public OrderStatus getStatus() { return status; }
    public Double getTotal() { return total; }
    public String getLast4() { return last4; }
    public Usuario getUsuario() { return usuario; }
    public List<OrderItem> getItems() { return items; }

    public void setId(Long id) { this.id = id; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    public void setDate(LocalDateTime date) { this.date = date; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public void setTotal(Double total) { this.total = total; }
    public void setLast4(String last4) { this.last4 = last4; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}
