-- Table types_pret
CREATE TABLE types_pret (
    id_type_pret SERIAL PRIMARY KEY,
    nom_type VARCHAR(100) NOT NULL,
    description TEXT,
    duree_max_mois INTEGER,
    montant_min NUMERIC(15,2),
    montant_max NUMERIC(15,2),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table taux_interet
CREATE TABLE taux_interet (
    id_taux SERIAL PRIMARY KEY,
    id_type_pret INTEGER NOT NULL,
    taux_annuel NUMERIC(5,3) NOT NULL,
    date_debut TIMESTAMP NOT NULL,
    date_fin TIMESTAMP,
    actif BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_type_pret) REFERENCES types_pret(id_type_pret)
);

-- Table pret
CREATE TABLE pret (
    id_pret SERIAL PRIMARY KEY,
    id_client INTEGER NOT NULL,
    id_type_pret INTEGER NOT NULL,
    id_taux INTEGER NOT NULL,
    montant NUMERIC(15,2) NOT NULL,
    duree_mois INTEGER NOT NULL,
    date_debut TIMESTAMP NOT NULL,
    date_fin TIMESTAMP NOT NULL,
    montant_mensuel NUMERIC(15,2) NOT NULL,
    capital_restant NUMERIC(15,2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_type_pret) REFERENCES types_pret(id_type_pret),
    FOREIGN KEY (id_taux) REFERENCES taux_interet(id_taux)
);

-- Table echeancier
CREATE TABLE echeancier (
    id_echeance SERIAL PRIMARY KEY,
    id_pret INTEGER NOT NULL,
    numero_echeance INTEGER NOT NULL,
    date_echeance TIMESTAMP NOT NULL,
    montant_echeance NUMERIC(15,2) NOT NULL,
    capital NUMERIC(15,2) NOT NULL,
    interet NUMERIC(15,2) NOT NULL,
    capital_restant NUMERIC(15,2) NOT NULL,
    statut VARCHAR(20) DEFAULT 'en_attente' CHECK (statut IN ('en_attente', 'paye', 'en_retard')),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (id_pret, numero_echeance),
    FOREIGN KEY (id_pret) REFERENCES pret(id_pret)
);

-- Table remboursement
CREATE TABLE remboursement (
    id_remboursement SERIAL PRIMARY KEY,
    id_echeance INTEGER NOT NULL,
    id_pret INTEGER NOT NULL,
    date_paiement TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    montant_paye NUMERIC(15,2) NOT NULL,
    mode_paiement VARCHAR(20) CHECK (mode_paiement IN ('virement', 'prelevement', 'cheque', 'especes')),
    reference_paiement VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (id_echeance) REFERENCES echeancier(id_echeance),
    FOREIGN KEY (id_pret) REFERENCES pret(id_pret)
);

-- Table pour l'historique des statuts de prêt
CREATE TABLE historique_statut_pret (
    id_historique SERIAL PRIMARY KEY,
    id_pret INTEGER NOT NULL,
    ancien_statut VARCHAR(20),
    nouveau_statut VARCHAR(20),
    date_changement TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    commentaire TEXT,
    FOREIGN KEY (id_pret) REFERENCES pret(id_pret)
);