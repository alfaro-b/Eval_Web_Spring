package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Interface permettant l'accès aux données des tâches.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les tâches en base de données.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Vérifie si une catégorie est associée à au moins une tâche.
     *
     * @param categoryId identifiant de la catégorie
     * @return true si au moins une tâche est associée à la catégorie, false sinon
     */
    boolean existsByCategoryId(Long categoryId);

    /**
     * Recherche les tâches par nom ou description, sans distinction de casse,
     * avec un filtre facultatif par catégorie.
     * Les tâches sont triées par date d'échéance croissante,
     * les tâches sans échéance étant placées à la fin.
     *
     * @param keyword mot-clé recherché
     * @param categoryId identifiant de la catégorie, null pour toutes les tâches, -1 pour les tâches sans catégorie
     * @return liste des tâches correspondant aux critères de recherche
     */
    // Requête JPQL : utilise l'entité Task et ses attributs.
    // LOWER : permet une recherche sans distinction de casse.
    // LIKE et CONCAT : recherchent le mot-clé dans le texte.
    // LEFT JOIN : conserve les tâches même si elles n'ont pas de catégorie.
    // categoryId null : aucun filtre par catégorie.
    // categoryId -1 : sélection des tâches sans catégorie.
    // Sinon, filtrage par identifiant de catégorie.
    // ASC : tri par date d'échéance croissante.
    // NULLS LAST : place les tâches sans échéance à la fin.
    // @Param : associe le paramètre Java au paramètre nommé (:paramètre) de la requête.
    @Query("""
        SELECT task FROM Task task
        LEFT JOIN task.category category
        WHERE (
            LOWER(task.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(task.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
        )
        AND (
            :categoryId IS NULL
            OR (:categoryId = -1 AND task.category IS NULL)
            OR category.id = :categoryId
        )
        ORDER BY task.dueDate ASC NULLS LAST
        """)
    List<Task> searchTasks(@Param("keyword") String keyword,
                           @Param("categoryId") Long categoryId);

}
