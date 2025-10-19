-- Insertion des types de prêt
INSERT INTO types_pret (nom_type, description, duree_max_mois, montant_min, montant_max) VALUES
('Prêt personnel', 'Prêt à la consommation pour projets personnels', 84, 1000.00, 75000.00),
('Prêt immobilier', 'Prêt pour acquisition immobilière', 300, 15000.00, 500000.00),
('Prêt automobile', 'Prêt pour achat de véhicule', 84, 5000.00, 80000.00),
('Prêt travaux', 'Prêt pour travaux de rénovation', 120, 2000.00, 50000.00),
('Crédit renouvelable', 'Réserve d''argent disponible', 60, 500.00, 20000.00);

-- Insertion des taux d'intérêt
INSERT INTO taux_interet (id_type_pret, taux_annuel, date_debut, date_fin, actif) VALUES
(1, 3.500, '2024-01-01 00:00:00', '2024-12-31 23:59:59', true),
(1, 3.750, '2024-06-01 00:00:00', NULL, true),
(2, 2.250, '2024-01-01 00:00:00', NULL, true),
(2, 2.100, '2023-06-01 00:00:00', '2023-12-31 23:59:59', false),
(3, 2.900, '2024-01-01 00:00:00', NULL, true),
(4, 3.200, '2024-01-01 00:00:00', NULL, true),
(5, 5.500, '2024-01-01 00:00:00', NULL, true);

-- Insertion des prêts
INSERT INTO pret (id_client, id_type_pret, id_taux, montant, duree_mois, date_debut, date_fin, montant_mensuel, capital_restant) VALUES
(1001, 1, 1, 15000.00, 48, '2024-01-15 00:00:00', '2027-12-15 00:00:00', 335.82, 12000.00),
(1002, 2, 3, 250000.00, 240, '2024-02-01 00:00:00', '2044-01-01 00:00:00', 1315.67, 248000.00),
(1003, 3, 5, 20000.00, 60, '2024-03-10 00:00:00', '2029-02-10 00:00:00', 358.50, 18500.00),
(1004, 1, 2, 8000.00, 36, '2024-04-05 00:00:00', '2027-03-05 00:00:00', 235.45, 7500.00),
(1005, 4, 6, 15000.00, 84, '2024-05-20 00:00:00', '2031-04-20 00:00:00', 205.80, 14800.00),
(1001, 5, 7, 5000.00, 24, '2024-06-01 00:00:00', '2026-05-01 00:00:00', 220.50, 4800.00);

-- Insertion de l'échéancier
INSERT INTO echeancier (id_pret, numero_echeance, date_echeance, montant_echeance, capital, interet, capital_restant, statut) VALUES
(1, 1, '2024-02-15 00:00:00', 335.82, 290.07, 45.75, 14709.93, 'paye'),
(1, 2, '2024-03-15 00:00:00', 335.82, 291.92, 43.90, 14418.01, 'paye'),
(1, 3, '2024-04-15 00:00:00', 335.82, 293.77, 42.05, 14124.24, 'paye'),
(1, 4, '2024-05-15 00:00:00', 335.82, 295.63, 40.19, 13828.61, 'en_attente'),
(1, 5, '2024-06-15 00:00:00', 335.82, 297.49, 38.33, 13531.12, 'en_attente'),
(2, 1, '2024-03-01 00:00:00', 1315.67, 854.17, 461.50, 249145.83, 'paye'),
(2, 2, '2024-04-01 00:00:00', 1315.67, 855.77, 459.90, 248290.06, 'paye'),
(2, 3, '2024-05-01 00:00:00', 1315.67, 857.37, 458.30, 247432.69, 'en_attente'),
(3, 1, '2024-04-10 00:00:00', 358.50, 308.33, 50.17, 19691.67, 'paye'),
(3, 2, '2024-05-10 00:00:00', 358.50, 309.08, 49.42, 19382.59, 'en_retard'),
(4, 1, '2024-05-05 00:00:00', 235.45, 212.45, 23.00, 7287.55, 'paye');

-- Insertion des remboursements
INSERT INTO remboursement (id_echeance, id_pret, date_paiement, montant_paye, mode_paiement, reference_paiement, statut) VALUES
(1, 1, '2024-02-14 10:30:00', 335.82, 'prelevement', 'PRELEV_001234', 'complet'),
(2, 1, '2024-03-13 14:15:00', 335.82, 'prelevement', 'PRELEV_001235', 'complet'),
(3, 1, '2024-04-12 09:45:00', 335.82, 'prelevement', 'PRELEV_001236', 'complet'),
(7, 2, '2024-02-28 16:20:00', 1315.67, 'virement', 'VIR_789456123', 'complet'),
(8, 2, '2024-03-29 11:10:00', 1315.67, 'virement', 'VIR_789456124', 'complet'),
(10, 3, '2024-04-09 13:25:00', 358.50, 'cheque', 'CHQ_456789', 'complet'),
(13, 4, '2024-05-04 15:40:00', 235.45, 'especes', 'CAISSE_001', 'complet');

-- Insertion de l'historique des statuts
INSERT INTO historique_statut_pret (id_pret, ancien_statut, nouveau_statut, date_changement, commentaire) VALUES
(1, 'en_attente', 'actif', '2024-01-15 10:00:00', 'Déblocage des fonds'),
(2, 'en_attente', 'actif', '2024-02-01 09:30:00', 'Déblocage des fonds pour achat immobilier'),
(3, 'en_attente', 'actif', '2024-03-10 11:15:00', 'Déblocage des fonds pour achat véhicule'),
(3, 'actif', 'en_retard', '2024-05-11 08:00:00', 'Retard de paiement détecté'),
(4, 'en_attente', 'actif', '2024-04-05 14:20:00', 'Déblocage des fonds'),
(5, 'en_attente', 'actif', '2024-05-20 16:45:00', 'Déblocage des fonds pour travaux'),
(6, 'en_attente', 'actif', '2024-06-01 10:30:00', 'Ouverture de crédit renouvelable');