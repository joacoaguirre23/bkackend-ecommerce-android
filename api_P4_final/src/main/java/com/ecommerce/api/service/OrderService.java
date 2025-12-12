package com.ecommerce.api.service;

import com.ecommerce.api.dto.CreateOrderRequest;
import com.ecommerce.api.dto.OrderDTO;
import com.ecommerce.api.dto.OrderDetailDTO; 
import com.ecommerce.api.dto.OrderItemDTO;

import com.ecommerce.api.model.Order;
import com.ecommerce.api.model.OrderItem;
import com.ecommerce.api.model.OrderStatus;
import com.ecommerce.api.model.Product; 
import com.ecommerce.api.model.Usuario;

import com.ecommerce.api.repository.OrderRepository;
import com.ecommerce.api.repository.ProductRepository; 
import com.ecommerce.api.repository.UsuarioRepository;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UsuarioRepository usuarioRepository;
    private final ProductRepository productRepository; // NUEVO

    public OrderService(OrderRepository orderRepository,
                        UsuarioRepository usuarioRepository,
                        ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.usuarioRepository = usuarioRepository;
        this.productRepository = productRepository; // NUEVO
    }


    // Crear pedido desde Android usando CreateOrderRequest
    // Android NO envía OrderDTO → envía CreateOrderRequest.
    // Este método no reemplaza lógica actual: es adicional.
    public Order createOrderAndroid(CreateOrderRequest req) {

        // Buscar usuario
        Usuario usuario = usuarioRepository.findById(req.userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Crear la orden con datos básicos recibidos
        Order order = new Order();
        order.setOrderNumber("ORD-" + System.currentTimeMillis());  // Generar número único simple
        order.setDate(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);   // estado por defecto
        order.setTotal(req.total);
        order.setLast4("0000");  // valor de prueba
        order.setUsuario(usuario);

        // Convertir items enviados desde Android → OrderItem
        List<OrderItem> items = new ArrayList<>();

        for (CreateOrderRequest.Item itemReq : req.items) {

            // buscar el producto en la BD
            Product product = productRepository.findById(itemReq.productId).orElse(null);

            OrderItem item = new OrderItem();
            item.setProductId(itemReq.productId);

            // Si el producto está en BD, usar los datos reales
            item.setProductName(product != null ? product.getName() : "Producto " + itemReq.productId);
            item.setPrice(product != null ? product.getPrice() : 0.0);
            item.setImage(product != null ? product.getImage() : null);

            item.setQuantity(itemReq.quantity);
            item.setOrder(order);  // Mantener relación

            items.add(item);
        }

        order.setItems(items);

        // Guardar orden + ítems en cascada
        return orderRepository.save(order);
    }




    // Crear pedido (método original)
    public Order createOrder(OrderDTO dto, Long usuarioId) {

        // Buscar usuario asociado
        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Crear entidad Order usando datos recibidos desde Android
        Order order = new Order(
                dto.orderNumber,
                LocalDateTime.now(),
                OrderStatus.valueOf(dto.status), // manejo seguro con ENUM
                dto.total,
                dto.last4,
                usuario
        );

        List<OrderItem> items = new ArrayList<>();

        // Crear OrderItem para cada producto recibido
        for (OrderItemDTO itemDTO : dto.items) {
            OrderItem item = new OrderItem(
                    itemDTO.productId,
                    itemDTO.productName,
                    itemDTO.price,
                    itemDTO.quantity,
                    itemDTO.image,
                    order // Enlaza el item con la orden (relación ManyToOne)
            );
            items.add(item);
        }

        // Asociar ítems a la orden (relación OneToMany)
        order.setItems(items);

        // Guardar pedido + ítems en cascada
        return orderRepository.save(order);
    }




    // Obtener todas las órdenes de un usuario (devuelve ENTIDADES) (devuelve entidades - causa bucle si se expone directamente)
    // Se usa solo internamente, NO se expone al controlador
    public List<Order> getOrdersByUsuario(Long usuarioId) {
        return orderRepository.findByUsuarioId(usuarioId);
    }



    // Convierte entidades → DTOs
    // Este método se usa en el OrderController para evitar el bucle infinito
    public List<OrderDTO> getOrdersDTOByUsuario(Long usuarioId) {

        // Obtener entidades
        List<Order> orders = orderRepository.findByUsuarioId(usuarioId);

        // Lista que devolveremos en formato seguro para JSON
        List<OrderDTO> dtoList = new ArrayList<>();

        for (Order order : orders) {

            // Crear DTO principal
            OrderDTO dto = new OrderDTO();
            dto.id = order.getId();   // <-- NECESARIO
            dto.orderNumber = order.getOrderNumber();
            dto.date = order.getDate().toString();  //  fijamos formato String para Android
            dto.status = order.getStatus().name();  //  ENUM → String
            dto.total = order.getTotal();
            dto.last4 = order.getLast4();

            // Convertir los OrderItem → OrderItemDTO
            List<OrderItemDTO> itemDTOs = new ArrayList<>();

            for (OrderItem item : order.getItems()) {
                OrderItemDTO i = new OrderItemDTO();
                i.productId = item.getProductId();
                i.productName = item.getProductName();
                i.price = item.getPrice();
                i.quantity = item.getQuantity();
                i.image = item.getImage();
                itemDTOs.add(i);
            }

            dto.items = itemDTOs;

            // Añadir el DTO final a la lista
            dtoList.add(dto);
        }

        return dtoList;
    }




    // Obtener el detalle completo de UN pedido
    // Este método servirá para la pantalla OrderDetail en Android
    public OrderDetailDTO getOrderDetail(Long orderId) {

        // Buscar la orden
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Orden no encontrada"));

        OrderDetailDTO dto = new OrderDetailDTO();

        // Copiar datos principales
        dto.orderNumber = order.getOrderNumber();
        dto.date = order.getDate().toString();
        dto.status = order.getStatus().name();
        dto.total = order.getTotal();
        dto.last4 = order.getLast4();

        // Convertir ítems del pedido
        dto.items = order.getItems().stream().map(item -> {
            OrderItemDTO i = new OrderItemDTO();
            i.productId = item.getProductId();
            i.productName = item.getProductName();
            i.price = item.getPrice();
            i.quantity = item.getQuantity();
            i.image = item.getImage();
            return i;
        }).toList();

        // A futuro: pago asociado
        dto.payment = null;

        return dto;
    }
}
