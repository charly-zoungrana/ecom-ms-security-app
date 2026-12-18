package net.zoungrana.orderservice.web;

import lombok.RequiredArgsConstructor;
import net.zoungrana.orderservice.entities.Order;
import net.zoungrana.orderservice.repositories.OrderRepository;
import net.zoungrana.orderservice.restClients.InventoryRestClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class OrderRestController {
    private final OrderRepository orderRepository;
    private final InventoryRestClient inventoryRestClient;

    @GetMapping("/orders")
    List<Order> getAllOrders(){
        List<Order> allOrders = orderRepository.findAll();
        allOrders.forEach(o->{
            o.getProductItems().forEach(pi->{
                pi.setProduct(inventoryRestClient.getProductById(pi.getProductId()));
            });
        });
        return allOrders;
    }

    @GetMapping("/orders/{id}")
    Order getOrderById(@PathVariable String id){
        Order order = orderRepository.findById(id).orElse(null);
        order.getProductItems().forEach(
                pi->pi.setProduct(inventoryRestClient.getProductById(pi.getProductId()))
        );
        return order;
    }
}
