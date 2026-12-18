
# ToDoList

## Présentation du projet

Application web de gestion de tâches réalisée dans le cadre de l'évaluation Spring de la formation CDA.

L'application permet à un utilisateur d'organiser et de suivre ses tâches
quotidiennes, de les associer facultativement à une catégorie et de les
visualiser selon leur statut : ToDo, In Progress ou Done.

## Fonctionnalités

### Gestion des tâches

- Consulter les tâches enregistrées.
- Ajouter, modifier et supprimer une tâche.
- Rechercher une tâche par son nom ou sa description.
- Filtrer les tâches par catégorie, y compris les tâches sans catégorie.
- Combiner la recherche par mot-clé et le filtre par catégorie.
- Réinitialiser les critères de recherche.
- Associer facultativement une tâche à une catégorie.
- Définir une date d'échéance facultative.
- Modifier le statut d'une tâche.
- Visualiser les tâches réparties en trois colonnes.
- Trier les tâches par date d'échéance croissante, avec les tâches sans échéance en dernier.
- Mettre en évidence les échéances dépassées.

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

### Ergonomie et expérience utilisateur

- Demande de confirmation avant la suppression d'une tâche ou d'une catégorie.
- Affichage de messages de succès après la création, la modification ou la suppression.
- Affichage de messages d'erreur en cas de non-respect des règles métier.
- Utilisation de Bootstrap pour harmoniser les interfaces.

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
- JavaScript (confirmation avant suppression)

## Architecture du projet

L'application repose sur une architecture en couches :

- `entities` : entités et modèle de données.
- `dao` : accès aux données.
- `service` : traitements et règles métier.
- `web` : contrôleurs Spring MVC.
- `templates` : vues Thymeleaf.
- `static` : ressources statiques.


## Installation et démarrage

### 1. Prérequis

- Java 17 (JDK)
- MariaDB
- Git
- IntelliJ IDEA (ou un autre environnement de développement)

### 2. Récupération du projet

Cloner le dépôt GitHub :

```bash
git clone https://github.com/alfaro-b/Eval_Web_Spring.git
```

Ouvrir le dossier `todolist` dans IntelliJ IDEA.

Vérifier que le projet utilise le JDK 17.

### 3. Création de la base de données

Créer une base de données MariaDB nommée `todolist`.

```sql
CREATE DATABASE IF NOT EXISTS todolist
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;
```

Créer un utilisateur dédié à l'application et lui attribuer
les droits sur cette base de données.

```sql
CREATE USER 'spring_user'@'localhost'
IDENTIFIED BY 'votre_mot_de_passe';

GRANT ALL PRIVILEGES ON todolist.*
TO 'spring_user'@'localhost';
```

Ces commandes peuvent être exécutées depuis phpMyAdmin.

### 4. Configuration de la connexion à la base de données

Le fichier de configuration se trouve dans :

`src/main/resources/application.properties`

La connexion à la base de données est configurée comme suit :

```properties
spring.datasource.url=jdbc:mariadb://localhost:3306/todolist
spring.datasource.username=spring_user
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

Adapter l'adresse, le port et le nom de l'utilisateur si nécessaire.

Le mot de passe n'est pas enregistré directement dans le fichier
de configuration. Il est récupéré depuis la variable
d'environnement `DB_PASSWORD`.

### 5. Configuration de la variable d'environnement

Dans IntelliJ IDEA :

1. Ouvrir le menu `Run > Edit Configurations`.
2. Sélectionner la configuration de lancement de l'application.
3. Accéder au champ `Environment variables`.
4. Ajouter la variable `DB_PASSWORD` avec le mot de passe
   de l'utilisateur MariaDB.
5. Enregistrer la configuration.

Exemple :

```text
DB_PASSWORD=votre_mot_de_passe
```

Cette configuration permet de ne pas versionner le mot de passe
de la base de données sur GitHub.

### 6. Démarrage de l'application

Vérifier que le serveur MariaDB est démarré.

Depuis IntelliJ IDEA, exécuter la classe principale Spring Boot
du projet.

Il est également possible de démarrer l'application depuis
un terminal PowerShell, dans le dossier `todolist` :

```powershell
$env:DB_PASSWORD="votre_mot_de_passe"
.\mvnw.cmd spring-boot:run
```

Lors du premier démarrage, Hibernate crée automatiquement
les tables correspondant aux entités JPA grâce à la configuration :

```properties
spring.jpa.hibernate.ddl-auto=update
```

### 7. Initialisation du jeu de données

Un jeu de données est disponible dans le dossier `docs` :

`docs/jeu_de_donnees.sql`

Après le premier démarrage de l'application :

1. Ouvrir phpMyAdmin.
2. Sélectionner la base de données `todolist`.
3. Ouvrir l'onglet SQL ou Importer.
4. Exécuter le contenu du fichier `jeu_de_donnees.sql`.

Ce fichier permet d'initialiser la base avec des catégories
et des exemples de tâches réparties selon différents statuts.

Cette opération est à effectuer uniquement lors de
l'initialisation de la base, afin d'éviter les doublons.

### 8. Accès à l'application

Une fois l'application démarrée, ouvrir un navigateur
et accéder à l'adresse suivante :

[http://localhost:8080/index](http://localhost:8080/index)


## Documentation

Le dossier `docs` contient les documents de conception du projet :

- Expression des besoins.
- Diagramme de cas d'utilisation.
- Diagramme de classes.
- Diagramme de classes global représentant l'architecture en couches, les packages, les classes, les interfaces et leurs relations.
- Diagramme de séquence.
- Spécifications fonctionnelles.
- Spécifications techniques.
- Maquette de la page d'accueil.
- Jeu de données SQL.

## Améliorations possibles

- Amélioration de la gestion des exceptions.
- Ajout de tests unitaires et d'intégration.
- Ajout d'un affichage des tâches par semaine ou sous forme de calendrier.
- Ajout d'une authentification permettant à chaque utilisateur de gérer ses propres tâches.

