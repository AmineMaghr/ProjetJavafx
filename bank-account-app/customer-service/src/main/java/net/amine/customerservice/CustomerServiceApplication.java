package net.amine.customerservice;

import net.amine.customerservice.config.GlobalConfig;
import net.amine.customerservice.entites.customer;
import net.amine.customerservice.repository.customerRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@EnableConfigurationProperties(GlobalConfig.class)
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }
    @Bean
    CommandLineRunner  commandLineRunner(customerRepository customerRepository) {
        return new CommandLineRunner() {
            @Override
            public void run(String... args) throws Exception {
             customer customer1 =customer.builder().
                     firstname("hassen")
                             .lastname("elhouni")
                                     .email("hassan@gmail.com").build();
                customer customer2 =customer.builder().
                        firstname("amine")
                        .lastname("maghrebi")
                        .email("amine@gmail.com").build();
             customerRepository.save(customer1);
             customerRepository.save(customer2);
            }
        };
    }

}
