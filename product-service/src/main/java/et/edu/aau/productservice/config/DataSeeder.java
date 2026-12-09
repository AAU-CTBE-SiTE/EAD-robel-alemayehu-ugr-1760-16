package et.edu.aau.productservice.config;

import et.edu.aau.productservice.entity.Product;
import et.edu.aau.productservice.repository.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.saveAll(List.of(
                        new Product(null, "Samsung 29", "Electronics", new BigDecimal("29000.00"), 15),
                        new Product(null, "Laptop", "Computers", new BigDecimal("50000.00"), 10),
                        new Product(null, "Mouse", "Accessories", new BigDecimal("1500.00"), 50),
                        new Product(null, "Keyboard", "Accessories", new BigDecimal("3500.00"), 30)
                ));
            }
        };
    }
}
