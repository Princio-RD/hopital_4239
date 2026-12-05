CREATE DATABASE hopitale;

\c hopitale;

CREATE TABLE IF NOT EXISTS personne (
    id_personne SERIAL PRIMARY KEY,
    nom VARCHAR(20) NOT NULL,
    prenom VARCHAR(20),
    adresse VARCHAR(15),
    telephone VARCHAR(15) NOT NULL UNIQUE,
    mdp VARCHAR(30) NOT NULL UNIQUE,
    role VARCHAR(10) NOT NULL DEFAULT 'PATIENT'
);

CREATE TABLE IF NOT EXISTS patients (
    id_patient SERIAL PRIMARY KEY,
    id_personne INTEGER NOT NULL UNIQUE,
    CONSTRAINT fk_patients_personne
        FOREIGN KEY (id_personne) REFERENCES personne(id_personne) ON DELETE CASCADE
);

INSERT INTO personne (nom, prenom, telephone, mdp, role)
VALUES ('Admin', 'admin', '0000000000', 'admin123', 'ADMIN')
ON CONFLICT (telephone) DO NOTHING;

CREATE TABLE IF NOT EXISTS maladie (
    id SERIAL PRIMARY KEY,
    libelle VARCHAR(20),
    description VARCHAR(100)
);

