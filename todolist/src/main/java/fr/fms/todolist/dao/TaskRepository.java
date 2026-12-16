package fr.fms.todolist.dao;

import fr.fms.todolist.entities.Task;
import fr.fms.todolist.entities.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Interface permettant l'accès aux données des tâches.
 * Hérite des méthodes de JpaRepository pour effectuer les opérations CRUD sur les tâches en base de données.
 */
public interface TaskRepository extends JpaRepository<Task, Long> {

    /**
     * Recherche les tâches dont le nom ou la description contient le texte recherché, sans distinction de casse.
     *
     * @param name texte recherché dans le nom
     * @param description texte recherché dans la description
     * @return liste des tâches correspondant à la recherche
     */
    List<Task> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description);

    /**
     * Recherche les tâches selon leur statut.
     *
     * @param status statut des tâches recherchées
     * @return liste des tâches correspondant au statut
     */
    List<Task> findByStatus(TaskStatus status);

    /**
     * Vérifie si une catégorie est associée à au moins une tâche.
     *
     * @param categoryId identifiant de la catégorie
     * @return true si au moins une tâche est associée à la catégorie, false sinon
     */
    boolean existsByCategoryId(Long categoryId);

}
