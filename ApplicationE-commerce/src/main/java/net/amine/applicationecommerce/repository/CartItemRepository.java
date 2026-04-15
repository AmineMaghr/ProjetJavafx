package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    // Chercher tous les produits dans un panier
    List<CartItem> findByCartId(Long cartId);

}
