package fr.fms.todolist.web;

import fr.fms.todolist.entities.Category;
import fr.fms.todolist.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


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

    // ==================== MÉTHODES ====================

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

    /**
     * Affiche le formulaire de création ou de modification d'une catégorie.
     *
     * @param model modèle contenant les données transmises à la vue
     * @param id identifiant facultatif de la catégorie à modifier
     * @return nom de la vue du formulaire
     */
    @GetMapping("/category")
    public String category(Model model,
                           @RequestParam(name="id", required = false) Long id) {
        Category category;

        if (id == null) {
            // Création d'une nouvelle catégorie
            category = new Category();
        } else {
            // Récupération de la catégorie existante
            category = categoryService.getCategoryById(id).orElseThrow(() -> new IllegalArgumentException("La catégorie n'existe pas."));
        }

        model.addAttribute("category", category);

        return "category";
    }

    /**
     * Crée ou modifie une catégorie après validation des données saisies et vérification des règles métier,
     * puis transmet un message de succès après redirection.
     *
     * @param category catégorie à enregistrer
     * @param bindingResult résultat de la validation
     * @param redirectAttributes permet de transmettre un message après redirection
     * @return formulaire en cas d'erreur ou redirection vers la liste des catégories
     */
    @PostMapping("/category/save")
    public String saveCategory(@ModelAttribute("category") @Valid Category category,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes) {

        // @Valid déclenche la validation des contraintes définies dans l'entité.
        // BindingResult contient les éventuelles erreurs de validation.

        // Retour au formulaire si les données saisies sont invalides
        if(bindingResult.hasErrors()) {
            return "category";
        }

        try {
            // Préparation du message selon le type d'opération
            String successMessage = category.getId() == null
                    ? "La catégorie a bien été créée."
                    : "La catégorie a bien été modifiée.";

            // Enregistrement après vérification des règles métier dans le service
            categoryService.saveCategory(category);

            // Transmission du message de succès après redirection
            redirectAttributes.addFlashAttribute("successMessage", successMessage);

        } catch (IllegalArgumentException e) {
            // Ajout manuel d'une erreur de validation sur le champ "name".
            // "duplicate" correspond au code choisi pour identifier l'erreur.
            // e.getMessage() récupère le message de l'exception levée par le service.
            // Le message sera affiché dans le formulaire grâce à th:errors.
            bindingResult.rejectValue("name", "duplicate", e.getMessage());
            return "category";
        }

        // Redirection après enregistrement réussi
        return "redirect:/categories";
    }

    /**
     * Supprime une catégorie existante si aucune tâche ne lui est associée,
     * et transmet un message de succès ou d'erreur après la redirection.
     *
     * @param id identifiant de la catégorie à supprimer
     * @param redirectAttributes permet de transmettre un message après redirection
     * @return redirection vers la page des catégories
     */
    @PostMapping("/category/delete")
    public String deleteCategory(@RequestParam("id") Long id,
                                 RedirectAttributes redirectAttributes) {

        try {
            categoryService.deleteCategory(id);

            // Transmission du message de succès après la redirection
            redirectAttributes.addFlashAttribute(
                    "successMessage", "La catégorie a bien été supprimée.");

        } catch (IllegalStateException e) {

            // Transmission du message d'erreur après la redirection
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }

        return "redirect:/categories";
    }

}
