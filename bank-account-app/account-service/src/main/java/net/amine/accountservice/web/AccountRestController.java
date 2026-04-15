package net.amine.accountservice.web;

import net.amine.accountservice.Clients.CustomerRestClient;
import net.amine.accountservice.entites.BankAccount;
import net.amine.accountservice.model.Customer;
import net.amine.accountservice.repository.BankAccountRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AccountRestController {

    private final BankAccountRepository repository;
    private final CustomerRestClient customerRestClient; // ✅ majuscule

    public AccountRestController(BankAccountRepository repository, CustomerRestClient customerRestClient) {
        this.repository = repository;
        this.customerRestClient = customerRestClient;
    }

    @GetMapping("/accounts")
    public List<BankAccount> accountList() {
        return repository.findAll();
    }

    @GetMapping("/accounts/{id}")
    public BankAccount bankAccountById(@PathVariable String id) {
        BankAccount bankAccount=  repository.findById(id).orElse(null);
        Customer customer =customerRestClient.findCustomerById(bankAccount.getCustomerId());
        bankAccount.setCustomer(customer);
        return bankAccount;
    }
}