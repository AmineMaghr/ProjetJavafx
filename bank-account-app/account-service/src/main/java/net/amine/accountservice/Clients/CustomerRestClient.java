package net.amine.accountservice.Clients;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import net.amine.accountservice.model.Customer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
@FeignClient(name = "CUSTOMER-SERVICE")
public interface CustomerRestClient {
    @GetMapping(value = "/customers/{id}", produces = "application/json")
    @CircuitBreaker(name ="customerService",fallbackMethod = "getDefaultcustomer")
    Customer findCustomerById(@PathVariable("id") Long id); // ✅ PathVariable obligatoire

    @GetMapping("/customers")
    List<Customer> findAllCustomers();
    default Customer getDefaultcustomer(Long id ,Exception e){
        Customer customer = new Customer();
        customer.setId(id);
        customer.setFirstName("not vailable");
        customer.setLastName("not vailable");
        return customer;
    }
}

