package fr.fms.todolist.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;


/**
 * Entité représentant une tâche.
 */
@Entity // Déclare une entité JPA
@Data // Génère les accesseurs, toString, equals et hashCode
@AllArgsConstructor // Génère un constructeur avec tous les attributs
@NoArgsConstructor // Génère un constructeur vide nécessaire à JPA
public class Task {

    // ==================== ATTRIBUTS ====================

    // Clé primaire générée automatiquement par la base de données
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Le nom est obligatoire.")
    @Size(min = 1, max = 100, message = "Le nom doit contenir entre 1 et 100 caractères.")
    private String name;

    private String description;

    // Utilise le format ISO (yyyy-MM-dd) pour assurer la compatibilité
    // avec le champ HTML de type date, notamment lors de la modification.
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dueDate;

    // Statut de la tâche, initialisé par défaut à TODO
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status = TaskStatus.TODO;

    // Association de plusieurs tâches à une même catégorie
    @ManyToOne
    private Category category;

    // ===================== MÉTHODES =====================

    /**
     * Vérifie si la date d'échéance d'une tâche non terminée est dépassée.
     *
     * @return true si la tâche est en retard, false sinon
     */
    public boolean isOverdue() {

        return dueDate != null
                && dueDate.isBefore(LocalDate.now())
                && status != TaskStatus.DONE;
    }

}
