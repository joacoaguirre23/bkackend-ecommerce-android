package com.ecommerce.api.dto;

public class PaymentDTO {

    public Long orderId;   // NUEVO: id de la orden asociada

    public String method;
    public Double amount;
    public String last4;

    // Si se quiere devolver info al frontend a futuro
    public String status;  // opcional
    public String date;    // opcional
}
