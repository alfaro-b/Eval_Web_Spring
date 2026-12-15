package fr.fms.todolist.web;

import fr.fms.todolist.entities.TaskStatus;
import fr.fms.todolist.service.CategoryService;
import fr.fms.todolist.service.TaskService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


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
     * Affiche les tâches réparties selon leur statut.
     *
     * @param model modèle contenant les données transmises à la vue
     * @return nom de la vue
     */
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("todoTasks",
                taskService.getTasksByStatus(TaskStatus.TODO));

        model.addAttribute("inProgressTasks",
                taskService.getTasksByStatus(TaskStatus.IN_PROGRESS));

        model.addAttribute("doneTasks",
                taskService.getTasksByStatus(TaskStatus.DONE));

        return "listTasks";
    }

}
