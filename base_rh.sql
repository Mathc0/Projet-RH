-- Script de création de la base du Projet RH
-- À lancer dans MySQL :  mysql -u root -p < base_rh.sql

CREATE DATABASE IF NOT EXISTS projet_rh;
USE projet_rh;

-- On supprime d'abord la table de liaison (elle dépend des deux autres)
DROP TABLE IF EXISTS employe_competence;
DROP TABLE IF EXISTS competence;
DROP TABLE IF EXISTS employe;

-- Mêmes attributs que la classe Employe (et que l'UML) :
-- matricule, nom, dateEmbauche, poste
CREATE TABLE employe (
    matricule     INT AUTO_INCREMENT PRIMARY KEY,
    nom           VARCHAR(50)  NOT NULL,
    date_embauche DATE         NOT NULL,
    poste         VARCHAR(50)  NOT NULL
);

-- Quelques données pour la démo
INSERT INTO employe (nom, date_embauche, poste) VALUES
    ('Dupont',  '2024-09-01', 'Développeur'),
    ('Martin',  '2023-02-15', 'Comptable'),
    ('Bernard', '2021-06-01', 'Responsable RH');

-- Catalogue des compétences (classe Competence) :
-- idCompetence, nomCompetence, dureeValidite (en mois)
CREATE TABLE competence (
    id_competence  INT AUTO_INCREMENT PRIMARY KEY,
    nom            VARCHAR(50) NOT NULL UNIQUE,
    duree_validite INT         NOT NULL
);

-- Quelle compétence possède quel employé, et depuis quand (dateAcquisition).
-- Un employé peut avoir plusieurs compétences, une compétence plusieurs employés.
-- ON DELETE CASCADE : si on supprime un employé, ses lignes ici disparaissent aussi.
CREATE TABLE employe_competence (
    matricule        INT  NOT NULL,
    id_competence    INT  NOT NULL,
    date_acquisition DATE NOT NULL,
    PRIMARY KEY (matricule, id_competence),
    FOREIGN KEY (matricule)     REFERENCES employe(matricule)        ON DELETE CASCADE,
    FOREIGN KEY (id_competence) REFERENCES competence(id_competence) ON DELETE CASCADE
);

INSERT INTO competence (nom, duree_validite) VALUES
    ('Java',                     60),
    ('Sauveteur secouriste (SST)', 24),
    ('Habilitation électrique',  36),
    ('SQL',                      60),
    ('Anglais professionnel',    36),
    ('Comptabilité générale',    60),
    ('Droit du travail',         24),
    ('Gestion de projet',        48),
    ('Sécurité incendie',        12),
    ('Excel avancé',             36);

INSERT INTO employe_competence (matricule, id_competence, date_acquisition) VALUES
    (1, 1, '2024-09-01'),
    (1, 2, '2023-05-10'),
    (1, 4, '2024-10-15'),
    (2, 6, '2023-02-15'),
    (2, 10, '2024-01-20'),
    (3, 2, '2025-03-20'),
    (3, 7, '2022-09-05'),
    (3, 5, '2021-11-30');
