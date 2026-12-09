package et.edu.aau.customerservice.config;

import et.edu.aau.customerservice.model.Customer;
import et.edu.aau.customerservice.repository.CustomerRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seedCustomers(CustomerRepository customerRepository) {
        return args -> {
            if (customerRepository.count() == 0) {
                customerRepository.saveAll(List.of(
                        new Customer("101", "Abebe Bikila", "abebe@example.com"),
                        new Customer("102", "Kebede Alemu", "kebede@example.com"),
                        new Customer("103", "Sara Tesfaye", "sara@example.com")
                ));
            }
        };
    }
}
