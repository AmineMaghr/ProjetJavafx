package net.amine.customerservice.repository;

import net.amine.customerservice.entites.customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
public interface customerRepository extends JpaRepository<customer,Long> {

}
