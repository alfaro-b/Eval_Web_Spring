package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


/**
 * Interface permettant l'accès aux données des catégories.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les catégories en base de données.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // Vérification de l'existence d'une catégorie par son nom
    boolean existsByNameIgnoreCase(String name);

    // Récupération des catégories par ordre alphabétique
    List<Category> findAllByOrderByNameAsc();
}
