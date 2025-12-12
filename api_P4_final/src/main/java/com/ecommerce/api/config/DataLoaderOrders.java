package com.ecommerce.api.config;

import com.ecommerce.api.model.*;
import com.ecommerce.api.repository.*;
import com.ecommerce.api.util.OrderNumberGenerator;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataLoaderOrders implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderNumberGenerator generator;

    public DataLoaderOrders(
            UsuarioRepository usuarioRepository,
            ProductRepository productRepository,
            OrderRepository orderRepository,
            OrderItemRepository orderItemRepository,
            OrderNumberGenerator generator
    ) {
        this.usuarioRepository = usuarioRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.generator = generator;
    }

    @Override
    public void run(String... args) throws Exception {

        //   EVITA DUPLICAR ÓRDENES
        if (orderRepository.count() > 0) {
            System.out.println("DataLoaderOrders: Ya existen órdenes, no se cargan datos.");
            return;
        }

        //   ASEGURAR USUARIO
        if (usuarioRepository.count() == 0) {
            Usuario usuario = new Usuario(
                    "Juan",
                    "Perez",
                    "juanperez@example.com",
                    "+56 9 1234 5678",
                    "123456"
            );
            usuarioRepository.save(usuario);
        }

        Usuario usuario = usuarioRepository.findAll().get(0);

        //   VALIDAR PRODUCTOS
        List<Product> productos = productRepository.findAll();

        if (productos.size() < 3) {
            System.out.println("No hay productos suficientes en la BD. Carga productos primero.");
            return;
        }

        //     ORDEN MOCK 1
        Order order1 = new Order();
        order1.setOrderNumber(generator.generate());          // ORD-XXXX
        order1.setDate(LocalDateTime.now().minusDays(2));     // Hace 2 días
        order1.setStatus(OrderStatus.DELIVERED);              // Entregado

        double total1 = productos.get(0).getPrice() + productos.get(1).getPrice();
        order1.setTotal(total1);
        order1.setLast4("1234");
        order1.setUsuario(usuario);

        orderRepository.save(order1);

        List<OrderItem> items1 = new ArrayList<>();

        items1.add(new OrderItem(
                productos.get(0).getId(),
                productos.get(0).getName(),
                productos.get(0).getPrice(),
                1,
                productos.get(0).getImage(),
                order1
        ));

        items1.add(new OrderItem(
                productos.get(1).getId(),
                productos.get(1).getName(),
                productos.get(1).getPrice(),
                1,
                productos.get(1).getImage(),
                order1
        ));

        orderItemRepository.saveAll(items1);

        //     ORDEN MOCK 2
        Order order2 = new Order();
        order2.setOrderNumber(generator.generate());
        order2.setDate(LocalDateTime.now().minusDays(1));     // Ayer
        order2.setStatus(OrderStatus.SHIPPED);                // Despachado

        double total2 = productos.get(2).getPrice();
        order2.setTotal(total2);
        order2.setLast4("5678");
        order2.setUsuario(usuario);

        orderRepository.save(order2);

        List<OrderItem> items2 = new ArrayList<>();

        items2.add(new OrderItem(
                productos.get(2).getId(),
                productos.get(2).getName(),
                productos.get(2).getPrice(),
                1,
                productos.get(2).getImage(),
                order2
        ));

        orderItemRepository.saveAll(items2);

        System.out.println("Órdenes mock creadas exitosamente.");
    }
}
