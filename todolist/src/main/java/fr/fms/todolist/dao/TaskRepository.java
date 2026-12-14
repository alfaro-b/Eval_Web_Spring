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

    // Recherche par nom ou description, sans distinction de casse
    List<Task> findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(
            String name, String description);

    // Recherche des tâches selon leur statut
    List<Task> findByStatus(TaskStatus status);

    // Vérification de l'existence de tâches associées à une catégorie
    boolean existsByCategoryId(Long categoryId);

}
