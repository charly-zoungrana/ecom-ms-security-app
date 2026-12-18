package net.zoungrana.orderservice.repositories;

import net.zoungrana.orderservice.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, String> {
}
