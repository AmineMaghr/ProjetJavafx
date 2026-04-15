package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Chercher toutes les commandes d’un utilisateur
    List<Order> findByUserId(Long userId);

}
