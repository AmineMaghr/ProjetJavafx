package net.amine.customerservice.web;

import net.amine.customerservice.entites.customer;
import net.amine.customerservice.repository.customerRepository;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

public class customerRestController {
    private customerRepository customerRepository ;

    public customerRestController (customerRepository customerRepository) {
        this.customerRepository = customerRepository;

    }
    @GetMapping("/customers")
    public List<customer> customerList() {
        return customerRepository.findAll();
    }
    @GetMapping("/customers/{id}")
    public customer customer(Long id) {
        return customerRepository.findById(id).get();
    }
}
