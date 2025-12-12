package com.ecommerce.api.controller;

import com.ecommerce.api.dto.PaymentDTO;
//import com.ecommerce.api.model.Payment;
import com.ecommerce.api.model.PaymentMethod;
import com.ecommerce.api.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@CrossOrigin(origins = "*")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    // Android llama a POST /payments con orderId, method, last4 y amount
    @PostMapping
    public ResponseEntity<Void> registerPayment(@RequestBody PaymentDTO dto) {

        paymentService.registerPayment(
                dto.orderId,
                PaymentMethod.valueOf(dto.method), // "CARD" → PaymentMethod.CARD
                dto.last4,
                dto.amount
        );

        return ResponseEntity.ok().build();
    }
}
