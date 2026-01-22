-- Base SQL Server pour le projet NASA Astronaut + Sécurité
--
-- Tables :
-- - profil : comptes (pseudo + email + password + actif)
-- - roles      : rôles Spring Security (ROLE_...)
-- - astronaut  : données métier

-- (Optionnel) Reset complet pour repartir de zéro :
-- DROP TABLE roles;
-- DROP TABLE profil;
-- DROP TABLE astronaut;

CREATE TABLE profil (
    id INT IDENTITY PRIMARY KEY,
    pseudo VARCHAR(50) NOT NULL,
    email VARCHAR(100) NOT NULL,
    password VARCHAR(100) NOT NULL,
    actif BIT NOT NULL
);

CREATE TABLE roles (
    id INT IDENTITY PRIMARY KEY,
    pseudo VARCHAR(50) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE astronaut (
    id INT IDENTITY PRIMARY KEY,
    firstname VARCHAR(50),
    lastname VARCHAR(50),
    birthday DATE,
    missions VARCHAR(255)
);

-- Compte admin de base (login = admin / mdp = admin)
INSERT INTO profil(pseudo, email, password, actif)
VALUES ('admin', 'admin@nasa.local', '{noop}admin', 1);

INSERT INTO roles(pseudo, role)
VALUES ('admin', 'ROLE_ADMIN');

-- Exemple de rôle pour un profil "normal" :
-- INSERT INTO roles(pseudo, role) VALUES ('pseudo', 'ROLE_EMPLOYE');
