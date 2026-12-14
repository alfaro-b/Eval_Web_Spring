package fr.fms.todolist.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * Entité représentant une catégorie.
 */
@Entity // Déclare une entité JPA
@Data // Génère les accesseurs, toString, equals et hashCode
@AllArgsConstructor // Génère un constructeur avec tous les attributs
@NoArgsConstructor // Génère un constructeur vide nécessaire à JPA
public class Category {

    // ==================== ATTRIBUTS ====================

    // Clé primaire générée automatiquement par la base de données
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    @Column(nullable = false, unique = true)
    private String name;


}
