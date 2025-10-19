-- ======================================================
-- 🏦 MODULE ÉPARGNE BANCAIRE - PostgreSQL (avec FK explicites)
-- ======================================================

-- 1. TABLE PRODUIT EPARGNE
CREATE TABLE produit_epargne (
    id_produit SERIAL PRIMARY KEY,
    libelle VARCHAR(100) NOT NULL,
    description TEXT,
    duree_minimum INTEGER,
    montant_minimum NUMERIC(15,2),
    penalite_retrait_anticipe NUMERIC(5,2) DEFAULT 0
);

-- 2. TABLE TAUX EPARGNE (Historique des taux)
CREATE TABLE taux_epargne (
    id_taux SERIAL PRIMARY KEY,
    id_produit INT NOT NULL,
    taux_interet NUMERIC(5,2) NOT NULL,
    date_debut DATE NOT NULL,
    date_fin DATE,
    CONSTRAINT fk_taux_produit
        FOREIGN KEY (id_produit) REFERENCES produit_epargne(id_produit)
        ON DELETE CASCADE
        ON UPDATE CASCADE
);

-- 3. TABLE COMPTE EPARGNE
CREATE TABLE compte_epargne (
    id_compte SERIAL PRIMARY KEY,
    numero_compte VARCHAR(30) UNIQUE NOT NULL,
    id_produit INT NOT NULL,
    date_ouverture TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    solde NUMERIC(15,2) DEFAULT 0.00,
    statut VARCHAR(20) DEFAULT 'ACTIF' CHECK (statut IN ('ACTIF', 'SUSPENDU', 'FERME')),
    CONSTRAINT fk_compte_produit
        FOREIGN KEY (id_produit) REFERENCES produit_epargne(id_produit)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- 4. TABLE TYPE OPERATION
CREATE TABLE type_operation (
    id_type SERIAL PRIMARY KEY,
    code VARCHAR(20) UNIQUE NOT NULL,
    libelle VARCHAR(100) NOT NULL
);

-- Insertion des types de base
INSERT INTO type_operation (code, libelle) VALUES
('DEPOT', 'Dépôt en compte'),
('RETRAIT', 'Retrait en compte'),
('INTERET', 'Intérêt crédité'),
('FRAIS', 'Frais de gestion');

-- 5. TABLE OPERATION EPARGNE
CREATE TABLE operation_epargne (
    id_operation SERIAL PRIMARY KEY,
    id_compte INT NOT NULL,
    id_type INT NOT NULL,
    montant NUMERIC(15,2) NOT NULL,
    date_operation TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    reference_transaction VARCHAR(50) UNIQUE,
    description TEXT,
    CONSTRAINT fk_operation_compte
        FOREIGN KEY (id_compte) REFERENCES compte_epargne(id_compte)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_operation_type
        FOREIGN KEY (id_type) REFERENCES type_operation(id_type)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- 6. TABLE INTERET EPARGNE
CREATE TABLE interet_epargne (
    id_interet SERIAL PRIMARY KEY,
    id_compte INT NOT NULL,
    montant_interet NUMERIC(15,2) NOT NULL,
    periode DATE NOT NULL,
    id_taux INT NOT NULL,
    date_calcul TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_interet_compte
        FOREIGN KEY (id_compte) REFERENCES compte_epargne(id_compte)
        ON DELETE CASCADE
        ON UPDATE CASCADE,
    CONSTRAINT fk_interet_taux
        FOREIGN KEY (id_taux) REFERENCES taux_epargne(id_taux)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);
