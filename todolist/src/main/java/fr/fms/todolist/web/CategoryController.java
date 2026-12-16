package fr.fms.todolist.web;

import fr.fms.todolist.service.CategoryService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;



/**
 * Contrôleur assurant la gestion des requêtes HTTP liées aux catégories.
 */
@Controller
public class CategoryController {
    // ==================== ATTRIBUTS ====================

    private final CategoryService categoryService;

    // ==================== CONSTRUCTEUR ====================

    /**
     * Injection du service des catégories par le constructeur.
     *
     * @param categoryService service de gestion des catégories
     */
    public CategoryController(CategoryService categoryService) {

        this.categoryService = categoryService;
    }

    // ==================== METHODES ====================

    /**
     * Affiche la liste des catégories.
     *
     * @param model modèle contenant les données transmises à la vue
     * @return nom de la vue
     */
    @GetMapping("/categories")
    public String categories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "listCategories";
    }

}
