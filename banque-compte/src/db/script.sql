
-- ✅ Table des statuts de compte (ex : Actif, Bloqué, Fermé)
CREATE TABLE statut (
    id_statut SERIAL PRIMARY KEY,
    nom VARCHAR(50) NOT NULL
);

-- ✅ Table des types de transaction (ex : Dépôt, Retrait, Virement)
CREATE TABLE type_transaction (
    id_type SERIAL PRIMARY KEY,
    nom VARCHAR(50) NOT NULL
);

-- ✅ Table des utilisateurs
CREATE TABLE utilisateur (
    id_utilisateur SERIAL PRIMARY KEY,
    nom VARCHAR(50) NOT NULL,
    mdp VARCHAR(100) NOT NULL
);

-- ✅ Table des comptes bancaires
CREATE TABLE compte (
    id_compte SERIAL PRIMARY KEY,
    numero INT NOT NULL UNIQUE,
    id_utilisateur INT NOT NULL,
    FOREIGN KEY (id_utilisateur) REFERENCES utilisateur(id_utilisateur)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ✅ Table des transactions (dépôt, retrait, etc.)
CREATE TABLE transaction (
    id_transaction SERIAL PRIMARY KEY,
    valeur NUMERIC(15,2) NOT NULL,
    date_ TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_type INT NOT NULL,
    id_compte INT NOT NULL,
    FOREIGN KEY (id_type) REFERENCES type_transaction(id_type)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_compte) REFERENCES compte(id_compte)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ✅ Table des mouvements de statut d’un compte
CREATE TABLE mvt_statut (
    id_mvt_statut SERIAL PRIMARY KEY,
    date_mvt TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    id_compte INT NOT NULL,
    id_statut INT NOT NULL,
    FOREIGN KEY (id_compte) REFERENCES compte(id_compte)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    FOREIGN KEY (id_statut) REFERENCES statut(id_statut)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- ==========================================================
--  INSERTIONS INITIALES (facultatives)
-- ==========================================================

-- 🟢 Statuts de compte
INSERT INTO statut (nom) VALUES ('Actif'), ('Bloqué'), ('Fermé');

-- 🟢 Types de transactions
INSERT INTO type_transaction (nom) VALUES ('Dépôt'), ('Retrait'), ('Virement');

-- 🟢 Utilisateurs de test
INSERT INTO utilisateur (nom, mdp) VALUES
('Rabe', '1234'),
('Rakoto', 'abcd');

-- 🟢 Comptes de test
INSERT INTO compte (numero, id_utilisateur) VALUES
(1001, 1),
(1002, 2);

-- 🟢 Transactions de test
INSERT INTO transaction (valeur, id_type, id_compte)
VALUES
(200000, 1, 1),
(50000, 2, 1),
(300000, 1, 2);

-- 🟢 Mouvements de statut
INSERT INTO mvt_statut (date_mvt, id_compte, id_statut)
VALUES
(NOW(), 1, 1),
(NOW(), 2, 1);
