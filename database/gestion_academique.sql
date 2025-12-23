CREATE DATABASE IF NOT EXISTS gestion_academique;
USE gestion_academique;

-- =====================
-- TABLE FILIERE
-- =====================
CREATE TABLE filiere (
                         id INT AUTO_INCREMENT PRIMARY KEY,
                         code VARCHAR(20) UNIQUE NOT NULL,
                         nom VARCHAR(100) NOT NULL,
                         description TEXT
);

-- =====================
-- TABLE COURS
-- =====================
CREATE TABLE cours (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       code VARCHAR(20) UNIQUE NOT NULL,
                       intitule VARCHAR(100) NOT NULL
);

-- =====================
-- TABLE ELEVE
-- =====================
CREATE TABLE eleve (
                       id INT AUTO_INCREMENT PRIMARY KEY,
                       matricule VARCHAR(20) UNIQUE NOT NULL,
                       nom VARCHAR(50),
                       prenom VARCHAR(50),
                       email VARCHAR(100),
                       statut ENUM('ACTIF','SUSPENDU') DEFAULT 'ACTIF',
                       filiere_id INT,
                       FOREIGN KEY (filiere_id) REFERENCES filiere(id)
);

-- =====================
-- TABLE DOSSIER ADMINISTRATIF
-- =====================
CREATE TABLE dossier_administratif (
                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                       numero_inscription VARCHAR(30) UNIQUE NOT NULL,
                                       date_creation DATE,
                                       eleve_id INT UNIQUE,
                                       FOREIGN KEY (eleve_id) REFERENCES eleve(id)
);

-- =====================
-- TABLE ASSOCIATION ELEVE - COURS
-- =====================
CREATE TABLE eleve_cours (
                             eleve_id INT,
                             cours_id INT,
                             PRIMARY KEY (eleve_id, cours_id),
                             FOREIGN KEY (eleve_id) REFERENCES eleve(id),
                             FOREIGN KEY (cours_id) REFERENCES cours(id)
);

-- =====================
-- TABLE ASSOCIATION FILIERE - COURS
-- =====================
CREATE TABLE filiere_cours (
                               filiere_id INT,
                               cours_id INT,
                               PRIMARY KEY (filiere_id, cours_id),
                               FOREIGN KEY (filiere_id) REFERENCES filiere(id),
                               FOREIGN KEY (cours_id) REFERENCES cours(id)
);
