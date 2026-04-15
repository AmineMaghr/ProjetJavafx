package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Chercher les produits par catégorie
    List<Product> findByCategoryId(Long categoryId);

    // Chercher par nom (recherche simple)
    List<Product> findByNameContainingIgnoreCase(String name);

}
