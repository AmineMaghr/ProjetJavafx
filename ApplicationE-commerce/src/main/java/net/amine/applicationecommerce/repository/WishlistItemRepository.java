package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {

    // Chercher tous les produits favoris d’un utilisateur
    List<WishlistItem> findByUserId(Long userId);

    // Vérifier si un produit est déjà dans les favoris d’un utilisateur
    boolean existsByUserIdAndProductId(Long userId, Long productId);

    // Supprimer un produit des favoris
    void deleteByUserIdAndProductId(Long userId, Long productId);
}