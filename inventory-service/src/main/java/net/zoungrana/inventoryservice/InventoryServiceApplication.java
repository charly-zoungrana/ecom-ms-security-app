package net.zoungrana.inventoryservice;

import net.zoungrana.inventoryservice.entities.Product;
import net.zoungrana.inventoryservice.repositories.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class InventoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(InventoryServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner init(ProductRepository productRepository) {

            return new CommandLineRunner() {
                @Override
                public void run(String... args) throws Exception {
                    int i=0;
                    for(String name:List.of("Computer","Smartphone","Printer")){
                        productRepository.save(
                                Product.builder()
                                        .id("P"+i)
                                        .name(name)
                                        .price(2000+Math.random()*1000)
                                        .quantity(10+ (int) (Math.random() * 500))
                                        .build()
                        );
                        i++;
                    }

                };
            };
    }

}
