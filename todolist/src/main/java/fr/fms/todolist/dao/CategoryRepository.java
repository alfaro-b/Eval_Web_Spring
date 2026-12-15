package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


/**
 * Interface permettant l'accès aux données des catégories.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les catégories en base de données.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {

    /**
     * Vérifie si une catégorie possède déjà ce nom, sans distinction de casse.
     *
     * @param name nom de la catégorie
     * @return true si le nom existe déjà, false sinon
     */
    boolean existsByNameIgnoreCase(String name);

    /**
     * Récupère les catégories par ordre alphabétique.
     *
     * @return liste des catégories triées par nom
     */
    List<Category> findAllByOrderByNameAsc();

    /**
     * Vérifie si une autre catégorie possède déjà ce nom.
     *
     * @param name nom de la catégorie
     * @param id identifiant de la catégorie à exclure
     * @return true si une autre catégorie possède ce nom
     */
    boolean existsByNameIgnoreCaseAndIdNot(String name, Long id);

}
