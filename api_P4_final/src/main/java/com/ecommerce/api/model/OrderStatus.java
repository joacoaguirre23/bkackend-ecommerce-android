package com.ecommerce.api.model;

public enum OrderStatus {
    PENDING,        // Pedido recibido PENDING
    PAID,           // Pagado PAID
    PROCESSING,     // Preparando pedido PROCESSING
    SHIPPED,        // En camino SHIPPED
    DELIVERED,      // Entregado DELIVERED
    CANCELLED       // Cancelado por el usuario o tienda CANCELLED
}
