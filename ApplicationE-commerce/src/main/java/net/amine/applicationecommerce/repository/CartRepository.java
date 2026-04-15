package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.Cart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    // Chercher le panier par utilisateur
    Cart findByUserId(Long userId);

}