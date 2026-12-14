-- Initialisation des catégories
INSERT INTO category (name) VALUES
    ('Personnel'),
    ('Professionnel'),
    ('Formation'),
    ('Autre');

-- Initialisation des tâches
INSERT INTO task (name, description, due_date, status, category_id)
VALUES
    ('Faire les courses', 'Acheter du pain et du lait',
    '2026-12-15', 'TODO',
    (SELECT id FROM category WHERE name = 'Personnel')),

    ('Réviser Java', 'Revoir les collections',
    NULL, 'TODO',
    (SELECT id FROM category WHERE name = 'Formation')),

    ('Développer TodoList', 'Créer les entités',
    '2026-12-16', 'IN_PROGRESS',
    (SELECT id FROM category WHERE name = 'Formation')),

    ('Préparer les UML', 'Réaliser les diagrammes',
    '2026-12-14', 'DONE',
    (SELECT id FROM category WHERE name = 'Formation')),

    ('Prendre rendez-vous', NULL, NULL, 'TODO', NULL);