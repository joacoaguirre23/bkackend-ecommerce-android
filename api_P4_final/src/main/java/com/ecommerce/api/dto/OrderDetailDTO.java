package com.ecommerce.api.dto;

import java.util.List;

public class OrderDetailDTO {

    public String orderNumber;
    public String date;
    public String status;
    public Double total;
    public String last4;

    public PaymentDTO payment;
    public List<OrderItemDTO> items;
}
