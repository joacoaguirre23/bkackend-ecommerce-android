package com.ecommerce.api.dto;

//import java.time.LocalDateTime;
import java.util.List;

//import com.ecommerce.api.model.OrderStatus;

public class OrderDTO {
    public Long id;                   // ← NUEVO: ID de la orden
    public String orderNumber;
    public String date;
    public String status;
    public Double total;
    public String last4;
    public List<OrderItemDTO> items;
}
