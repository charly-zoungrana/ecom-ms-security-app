package net.zoungrana.orderservice;

import net.zoungrana.orderservice.entities.Order;
import net.zoungrana.orderservice.entities.ProductItem;
import net.zoungrana.orderservice.enums.OrderState;
import net.zoungrana.orderservice.model.Product;
import net.zoungrana.orderservice.repositories.OrderRepository;
import net.zoungrana.orderservice.repositories.ProductItemRepository;
import net.zoungrana.orderservice.restClients.InventoryRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@SpringBootApplication
@EnableFeignClients
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(OrderRepository orderRepository,
                           ProductItemRepository productItemRepository,
                           InventoryRestClient inventoryRestClient
                           ){
        return args -> {
            List<Product> allProducts = inventoryRestClient.getAllProducts();
            for (int i = 0; i < 5; i++) {
                Order order = Order.builder()
                        .id(UUID.randomUUID().toString())
                        .date(LocalDate.now())
                        .state(OrderState.PENDING)
                        .build();
                Order savedOrder = orderRepository.save(order);

                allProducts.forEach(p->{
                    ProductItem productItem = ProductItem.builder()
                            .productId(p.getId())
                            .quantity(new Random().nextInt(20))
                            .price(p.getPrice())
                            .order(savedOrder)
                            .build();
                    productItemRepository.save(productItem);
                });

            }

        };
    }

}
