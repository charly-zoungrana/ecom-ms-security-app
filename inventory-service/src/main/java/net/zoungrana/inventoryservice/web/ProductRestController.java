package net.zoungrana.inventoryservice.web;

import lombok.RequiredArgsConstructor;
import net.zoungrana.inventoryservice.entities.Product;
import net.zoungrana.inventoryservice.repositories.ProductRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ProductRestController {

    private final ProductRepository productRepository;

    @GetMapping("/products")
   //@PreAuthorize("hasAuthority('ADMIN')")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/{id}")
    //@PreAuthorize("hasAuthority('USER')")
    public Product getProductById(@PathVariable String id) {
        return productRepository.findById(id).orElse(null);
    }

    @GetMapping("/auth")
    public Authentication getAuth(Authentication authentication){
        return authentication;
    }
}
