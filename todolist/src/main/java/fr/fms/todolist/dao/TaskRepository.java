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
     * Recherche les tâches par nom ou description, sans distinctionde casse,
     * et les trie par date d'échéance croissante.
     * Les tâches sans échéance sont placées à la fin.
     *
     * @param keyword mot-clé recherché
     * @return liste des tâches correspondant à la recherche
     */
    // Requête JPQL : utilise l'entité Task et ses attributs.
    // LOWER : permet une recherche sans distinction de casse.
    // LIKE et CONCAT : recherchent le mot-clé dans le texte.
    // ASC : tri par date d'échéance croissante.
    // NULLS LAST : place les tâches sans échéance à la fin.
    // @Param : associe le paramètre Java au paramètre de la requête.
    @Query("""
        SELECT task FROM Task task
        WHERE LOWER(task.name) LIKE LOWER(CONCAT('%', :keyword, '%'))
        OR LOWER(task.description) LIKE LOWER(CONCAT('%', :keyword, '%'))
        ORDER BY task.dueDate ASC NULLS LAST
        """)
    List<Task> searchTasks(@Param("keyword") String keyword);

}
