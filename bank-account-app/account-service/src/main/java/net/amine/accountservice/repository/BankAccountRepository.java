package net.amine.accountservice.repository;

import net.amine.accountservice.entites.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount,String> {


}
