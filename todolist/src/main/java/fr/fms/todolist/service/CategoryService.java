package fr.fms.todolist.service;

import fr.fms.todolist.dao.CategoryRepository;
import fr.fms.todolist.dao.TaskRepository;
import fr.fms.todolist.entities.Category;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


/**
 * Service assurant la gestion des catégories et l'application des règles métier associées.
 */
@Service
public class CategoryService {

    // ==================== ATTRIBUTS ====================

    private final CategoryRepository categoryRepository;
    private final TaskRepository taskRepository;

    // ================== CONSTRUCTEUR ==================

    /**
     * Constructeur permettant l'injection des repositories des categories et des tâches.
     *
     * @param categoryRepository repository des catégories
     * @param taskRepository repository des tâches
     */
    public CategoryService(CategoryRepository categoryRepository, TaskRepository taskRepository) {
        this.categoryRepository = categoryRepository;
        this.taskRepository = taskRepository;
    }

    // ===================== MÉTHODES =====================

    /**
     * Récupère les catégories par ordre alphabétique.
     *
     * @return liste des catégories triées par nom
     */
    public List<Category> getAllCategories() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    /**
     * Récupère une catégorie par son identifiant.
     *
     * @param id identifiant de la catégorie
     * @return un Optional contenant la catégorie si elle existe
     */
    public Optional<Category> getCategoryById(Long id) {
        return categoryRepository.findById(id);
    }

    /**
     * Ajoute ou modifie une catégorie.
     *
     * @param category catégorie à enregistrer
     * @throws IllegalArgumentException si le nom est déjà utilisé
     */
    public void saveCategory(Category category) {

        if (category.getId() == null) {
            // Vérification lors de la création
            if (existsByName(category.getName())) {
                throw new IllegalArgumentException(
                        "Cette catégorie existe déjà.");
            }
        } else {
            // Vérification lors de la modification
            if (categoryRepository.existsByNameIgnoreCaseAndIdNot(
                    category.getName(), category.getId())) {
                throw new IllegalArgumentException(
                        "Cette catégorie existe déjà.");
            }
        }

        categoryRepository.save(category);
    }

    /**
     * Supprime une catégorie si aucune tâche ne lui est rattachée.
     *
     * @param id identifiant de la catégorie à supprimer
     * @throws IllegalStateException si la catégorie contient des tâches
     */
    public void deleteCategory(Long id) {
        if (taskRepository.existsByCategoryId(id)) {
            throw new IllegalStateException(
                    "Impossible de supprimer une catégorie contenant des tâches. Veuillez supprimer au préalable les tâches correspondantes");
        }

        categoryRepository.deleteById(id);
    }

    /**
     * Vérifie si une catégorie existe déjà avec ce nom,
     * sans distinction de casse.
     *
     * @param name nom de la catégorie
     * @return true si le nom existe déjà, false sinon
     */
    public boolean existsByName(String name) {
        return categoryRepository.existsByNameIgnoreCase(name);
    }

}
