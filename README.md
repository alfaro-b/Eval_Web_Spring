
# ToDoList

## Présentation du projet

Application web de gestion de tâches réalisée dans le cadre de l'évaluation Spring de la formation CDA.

L'application permet à un utilisateur d'organiser et de suivre ses tâches quotidiennes, de les classer par catégorie et de les visualiser selon leur statut : ToDo, In Progress ou Done.

## Fonctionnalités

### Gestion des tâches

- Consulter les tâches enregistrées.
- Ajouter, modifier et supprimer une tâche.
- Rechercher une tâche par son nom ou sa description.
- Associer une tâche à une catégorie.
- Définir une date d'échéance.
- Modifier le statut d'une tâche.
- Visualiser les tâches réparties en trois colonnes.

### Gestion des catégories

- Consulter les catégories.
- Ajouter, modifier et supprimer une catégorie.
- Vérifier l'unicité du nom des catégories.
- Empêcher la suppression d'une catégorie associée à des tâches.

### Validation des données

- Vérification des champs obligatoires.
- Contrôle de la longueur des noms.
- Gestion des doublons de catégories.
- Affichage des messages d'erreur dans l'interface.

## Technologies utilisées

- Java 17
- Spring Boot
- Spring MVC
- Spring Data JPA
- Hibernate
- MariaDB
- Thymeleaf
- Thymeleaf Layout Dialect
- Bootstrap
- Lombok
- Jakarta Validation
- Maven
- Git / GitHub

## Architecture du projet

L'application repose sur une architecture en couches :

- `entities` : entités et modèle de données.
- `dao` : accès aux données.
- `service` : traitements et règles métier.
- `web` : contrôleurs Spring MVC.
- `templates` : vues Thymeleaf.
- `static` : ressources statiques.

## Installation et démarrage

1. Cloner le dépôt GitHub.
2. Ouvrir le projet `todolist` dans IntelliJ IDEA.
3. Créer une base de données MariaDB nommée `todolist`.
4. Configurer la connexion à la base de données dans `application.properties`.
5. Renseigner la variable d'environnement `DB_PASSWORD`.
6. Démarrer l'application Spring Boot.
7. Exécuter le fichier `jeu_de_donnees.sql` disponible dans le dossier `docs` pour initialiser les données.

L'application est accessible à l'adresse :

http://localhost:8080/index

## Documentation

Le dossier `docs` contient les documents de conception du projet :

- Expression des besoins.
- Diagramme de cas d'utilisation.
- Diagramme de classes.
- Diagramme de séquence.
- Spécifications fonctionnelles.
- Spécifications techniques.
- Maquette de la page d'accueil.
- Jeu de données SQL.

## Améliorations possibles

- Amélioration de la gestion des exceptions.
- Ajout d'une confirmation avant suppression.
- Ajout d'un filtre par catégorie.
- Tri des tâches par date d'échéance.
- Mise en évidence des tâches dont la date d'échéance est dépassée.
