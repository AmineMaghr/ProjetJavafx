package net.amine.applicationecommerce.repository;

import net.amine.applicationecommerce.entites.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // On peut ajouter recherche par nom
    Category findByName(String name);

}