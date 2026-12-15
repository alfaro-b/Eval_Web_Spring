package fr.fms.todolist.service;

import fr.fms.todolist.dao.TaskRepository;
import fr.fms.todolist.entities.Task;
import fr.fms.todolist.entities.TaskStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


/**
 * Service assurant la gestion des tâches.
 */
@Service
public class TaskService {

    // ==================== ATTRIBUTS ====================

    private final TaskRepository taskRepository;

    // ================== CONSTRUCTEUR ==================

    /**
     * Constructeur permettant l'injection du repository des tâches.
     *
     * @param taskRepository repository des tâches
     */
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // ===================== MÉTHODES =====================

    /**
     * Récupère une tâche par son identifiant.
     *
     * @param id identifiant de la tâche
     * @return un Optional contenant la tâche si elle existe
     */
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    /**
     * Ajoute une nouvelle tâche ou enregistre les modifications d'une tâche existante.
     *
     * @param task tâche à enregistrer
     */
    public void saveTask(Task task) {
        taskRepository.save(task);
    }

    /**
     * Supprime une tâche par son identifiant.
     *
     * @param id identifiant de la tâche à supprimer
     */
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }

    /**
     * Modifie le statut d'une tâche existante.
     *
     * @param id identifiant de la tâche
     * @param status nouveau statut de la tâche
     * @throws IllegalArgumentException si la tâche n'existe pas
     */
    public void updateTaskStatus(Long id, TaskStatus status) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "La tâche n'existe pas."));

        task.setStatus(status);
        taskRepository.save(task);
    }

    /**
     * Récupère l'ensemble des tâches enregistrées.
     *
     * @return liste des tâches
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Recherche les tâches dont le nom ou la description contient le mot-clé, sans distinction de casse.
     *
     * @param keyword mot-clé recherché
     * @return liste des tâches correspondant à la recherche
     */
    public List<Task> searchTasks(String keyword) {
        return taskRepository.findByNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }

    /**
     * Recherche les tâches par mot-clé et par statut.
     *
     * @param keyword mot-clé recherché
     * @param taskStatus statut des tâches recherchées
     * @return liste des tâches correspondantes
     */
    public List<Task> getTasksByStatus(String keyword, TaskStatus taskStatus) {

        // Recherche des tâches correspondant au mot-clé
        List<Task> tasks = searchTasks(keyword);

        // Création d'une liste pour les tâches du statut demandé
        List<Task> filteredTasks = new ArrayList<>();

        // Filtrage des tâches par statut
        for (Task task : tasks) {
            if (task.getStatus() == taskStatus) {
                filteredTasks.add(task);
            }
        }

        return filteredTasks;
    }

}
