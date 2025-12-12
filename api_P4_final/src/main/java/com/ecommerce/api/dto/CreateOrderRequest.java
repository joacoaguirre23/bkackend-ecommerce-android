package com.ecommerce.api.dto;

import java.util.List;

public class CreateOrderRequest {

    public Long userId;   // ID del usuario que realiza la compra
    public Double total;  // Total calculado por Android

    public List<Item> items; // Lista de productos comprados

    public static class Item {
        public Long productId;
        public Integer quantity;
    }
}
