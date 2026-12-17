-- Script de création de la base du Projet RH
-- À lancer dans MySQL :  mysql -u root -p < base_rh.sql

CREATE DATABASE IF NOT EXISTS projet_rh;
USE projet_rh;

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
