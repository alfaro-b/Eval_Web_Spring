package fr.fms.todolist.web;

import fr.fms.todolist.entities.Task;
import fr.fms.todolist.entities.TaskStatus;
import fr.fms.todolist.service.CategoryService;
import fr.fms.todolist.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


/**
 * Contrôleur assurant la gestion des requêtes HTTP liées aux tâches.
 */
@Controller
public class TaskController {

    // ==================== ATTRIBUTS ====================

    private final TaskService taskService;
    private final CategoryService categoryService;

    // ==================== CONSTRUCTEUR ====================

    /**
     * Injection des services des tâches et des catégories par le constructeur.
     *
     * @param taskService service de gestion des tâches
     * @param categoryService service de gestion des catégories
     */
    public TaskController(TaskService taskService, CategoryService categoryService) {
        this.taskService = taskService;
        this.categoryService = categoryService;
    }

    // ==================== METHODES ====================

    /**
     * Affiche les tâches réparties selon leur statut,
     * avec une recherche par mot-clé et un filtre facultatif par catégorie.
     *
     * @param model modèle contenant les données transmises à la vue
     * @param keyword mot-clé recherché
     * @param categoryId identifiant de la catégorie sélectionnée, null pour toutes les tâches, -1 pour les tâches sans catégorie
     * @return nom de la vue
     */
    @GetMapping("/index")
    public String index(Model model,
                        @RequestParam(name = "keyword", defaultValue = "") String keyword,
                        @RequestParam(name = "categoryId", required = false) Long categoryId) {

        // Répartition des tâches par statut selon les critères de recherche
        model.addAttribute("todoTasks",
                taskService.getTasksByStatus(keyword, categoryId, TaskStatus.TODO));

        model.addAttribute("inProgressTasks",
                taskService.getTasksByStatus(keyword, categoryId, TaskStatus.IN_PROGRESS));

        model.addAttribute("doneTasks",
                taskService.getTasksByStatus(keyword, categoryId, TaskStatus.DONE));

        // Liste des catégories pour alimenter le filtre
        model.addAttribute("categories", categoryService.getAllCategories());

        // Conservation des critères de recherche dans la vue
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);

        return "listTasks";
    }

    /**
     * Modifie le statut d'une tâche existante.
     *
     * @param id identifiant de la tâche
     * @param taskStatus nouveau statut de la tâche
     * @return redirection vers la page d'accueil
     */
    @PostMapping("/task/status")
    public String updateStatus(
            @RequestParam("id") Long id,
            @RequestParam("status") TaskStatus taskStatus) {

        taskService.updateTaskStatus(id, taskStatus);

        return "redirect:/index";
    }

    /**
     * Supprime une tâche existante et transmet un message de confirmation après la suppression.
     *
     * @param id identifiant de la tâche à supprimer
     * @param redirectAttributes permet de transmettre un message après la redirection
     * @return redirection vers la page d'accueil
     */
    @PostMapping("/task/delete")
    public String deleteTask(@RequestParam("id") Long id,
                             RedirectAttributes redirectAttributes) {

        taskService.deleteTask(id);

        redirectAttributes.addFlashAttribute("successMessage", "La tâche a bien été supprimée.");

        return "redirect:/index";
    }

    /**
     * Affiche le formulaire de création ou de modification d'une tâche.
     *
     * @param model modèle contenant les données transmises à la vue
     * @param id identifiant facultatif de la tâche à modifier
     * @return nom de la vue du formulaire
     */
    @GetMapping("/task")
    public String task(Model model,
                       @RequestParam(name="id", required = false) Long id) {
        Task task;

        if (id == null) {
            // Création d'une nouvelle tâche
            task = new Task();
        } else {
            // Récupération de la tâche existante
            task = taskService.getTaskById(id).orElseThrow(() -> new IllegalArgumentException("La tâche n'existe pas."));
        }

        model.addAttribute("task", task);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "task";
    }

    /**
     * Crée ou modifie une tâche après validation des données saisies
     * et transmet un message de succès après redirection.
     *
     * @param task tâche à enregistrer
     * @param bindingResult résultat de la validation
     * @param model modèle contenant les données transmises à la vue
     * @param redirectAttributes permet de transmettre un message après redirection
     * @return formulaire en cas d'erreur ou redirection vers l'accueil
     */
    @PostMapping("/task/save")
    public String saveTask(@ModelAttribute("task") @Valid Task task,
                           BindingResult bindingResult,
                           Model model,
                           RedirectAttributes redirectAttributes) {

        if(bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "task";
        }

        // Préparation du message selon le type d'opération
        String successMessage = task.getId() == null
                ? "La tâche a bien été créée."
                : "La tâche a bien été modifiée.";

        // Enregistrement de la tâche
        taskService.saveTask(task);

        // Transmission du message de succès après redirection
        redirectAttributes.addFlashAttribute("successMessage", successMessage);

        return "redirect:/index";
    }

}
