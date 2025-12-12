package com.ecommerce.api.controller;

import com.ecommerce.api.dto.CreateOrderRequest;
import com.ecommerce.api.dto.OrderDTO;
import com.ecommerce.api.dto.OrderDetailDTO;
import com.ecommerce.api.model.Order;
import com.ecommerce.api.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Android envía el POST a /orders
    // ahora devuelve Order para que Android reciba el id
    @PostMapping
    public Order createOrderFromAndroid(@RequestBody CreateOrderRequest req) {
        return orderService.createOrderAndroid(req);
    }

    // POST original, para compatibilidad futura
    @PostMapping("/{usuarioId}")
    public Order createOrder(
            @PathVariable Long usuarioId,
            @RequestBody OrderDTO dto
    ) {
        return orderService.createOrder(dto, usuarioId);
    }

    // Obtener todas las órdenes de un usuario en formato DTO
    @GetMapping("/user/{usuarioId}")
    public List<OrderDTO> getOrdersDTO(@PathVariable Long usuarioId) {
        return orderService.getOrdersDTOByUsuario(usuarioId);
    }

    // Obtener el detalle de un pedido específico
    @GetMapping("/detail/{orderId}")
    public OrderDetailDTO getOrderDetail(@PathVariable Long orderId) {
        return orderService.getOrderDetail(orderId);
    }
}
