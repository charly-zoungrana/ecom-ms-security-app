package net.zoungrana.inventoryservice.repositories;

import net.zoungrana.inventoryservice.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, String> {
}
