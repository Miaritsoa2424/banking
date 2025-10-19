-- Insertion des produits d'épargne
INSERT INTO produit_epargne (libelle, description, duree_minimum, montant_minimum, penalite_retrait_anticipe) VALUES
('Livret A', 'Compte d''épargne réglementé exonéré d''impôts', 0, 10.00, 0.00),
('LDDS', 'Livret de Développement Durable et Solidaire', 0, 15.00, 0.00),
('PEL', 'Plan Épargne Logement - épargne pour projet immobilier', 48, 225.00, 1.50),
('CEL', 'Compte Épargne Logement - version simplifiée du PEL', 18, 300.00, 1.00),
('Livret Jeune', 'Épargne réservée aux 12-25 ans', 0, 10.00, 0.00),
('Compte sur Carnet', 'Épargne traditionnelle avec retraits limités', 12, 100.00, 0.50),
('PER', 'Plan Épargne Retraite - épargne longue durée', 60, 500.00, 2.00),
('Assurance Vie', 'Support en euros - capital garanti', 96, 1000.00, 3.00);

-- Insertion des taux d'intérêt historiques
INSERT INTO taux_epargne (id_produit, taux_interet, date_debut, date_fin) VALUES
-- Taux pour Livret A (id_produit = 1)
(1, 3.00, '2023-02-01', '2024-01-31'),
(1, 3.50, '2024-02-01', '2024-07-31'),
(1, 4.00, '2024-08-01', NULL),

-- Taux pour LDDS (id_produit = 2)
(2, 3.00, '2023-02-01', '2024-01-31'),
(2, 3.50, '2024-02-01', '2024-07-31'),
(2, 4.00, '2024-08-01', NULL),

-- Taux pour PEL (id_produit = 3)
(3, 2.00, '2020-01-01', '2022-12-31'),
(3, 2.20, '2023-01-01', '2023-12-31'),
(3, 2.50, '2024-01-01', NULL),

-- Taux pour CEL (id_produit = 4)
(4, 1.00, '2020-01-01', '2022-12-31'),
(4, 1.25, '2023-01-01', '2023-12-31'),
(4, 1.50, '2024-01-01', NULL),

-- Taux pour Livret Jeune (id_produit = 5)
(5, 3.50, '2023-01-01', '2023-12-31'),
(5, 4.50, '2024-01-01', NULL),

-- Taux pour Compte sur Carnet (id_produit = 6)
(6, 0.50, '2023-01-01', '2023-12-31'),
(6, 0.75, '2024-01-01', NULL),

-- Taux pour PER (id_produit = 7)
(7, 2.50, '2023-01-01', '2023-12-31'),
(7, 3.00, '2024-01-01', NULL),

-- Taux pour Assurance Vie (id_produit = 8)
(8, 2.80, '2023-01-01', '2023-12-31'),
(8, 3.20, '2024-01-01', NULL);


-- Insertion des comptes d'épargne
INSERT INTO compte_epargne (numero_compte, id_produit, date_ouverture, solde, statut) VALUES
-- Comptes Livret A (id_produit = 1)
('LA-2024-001', 1, '2024-01-15 09:30:00', 1250.50, 'ACTIF'),

-- Comptes LDDS (id_produit = 2)
('LDDS-2024-001', 2, '2024-03-05 11:20:00', 12000.00, 'ACTIF'),

-- Comptes PEL (id_produit = 3)
('PEL-2022-123', 3, '2022-06-10 08:30:00', 15200.00, 'ACTIF'),

-- Comptes CEL (id_produit = 4)
('CEL-2023-001', 4, '2023-04-12 09:45:00', 3600.00, 'ACTIF'),

-- Comptes Livret Jeune (id_produit = 5)
('LJ-2024-012', 5, '2024-01-08 15:20:00', 650.00, 'ACTIF'),

-- Comptes sur Carnet (id_produit = 6)
('CARNET-2023-123', 6, '2023-12-05 10:30:00', 5000.00, 'ACTIF');