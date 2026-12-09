package et.edu.aau.orderservice.config;

import et.edu.aau.orderservice.entities.Order;
import et.edu.aau.orderservice.repositories.OrderRepository;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedOrders(OrderRepository orderRepository) {
        return args -> {
            if (orderRepository.count() == 0) {
                orderRepository.saveAll(List.of(
                        new Order(null, "Laptop", 1, new BigDecimal("50000.00"), "101"),
                        new Order(null, "Mouse", 2, new BigDecimal("1500.00"), "101"),
                        new Order(null, "Samsung 29", 1, new BigDecimal("29000.00"), "102"),
                        new Order(null, "Keyboard", 1, new BigDecimal("3500.00"), "103")
                ));
            }
        };
    }
}
