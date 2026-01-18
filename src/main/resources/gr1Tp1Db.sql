DROP DATABASE IF EXISTS gr1Tp1Db;
CREATE DATABASE gr1Tp1Db;
USE gr1Tp1Db;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    login VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL
);

CREATE TABLE authors (
    matricule INT AUTO_INCREMENT PRIMARY KEY,
    firstname VARCHAR(100) NOT NULL,
    lastname VARCHAR(100) NOT NULL,
    gender VARCHAR(20) CHECK (gender IN ('Masculin', 'Féminin'))
);

CREATE TABLE books (
    isbn INT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    release_date DATE,
    editor VARCHAR(50) CHECK (editor IN ('ENI', 'DUNOD', 'FIRST')),
    author_id INT,
    FOREIGN KEY (author_id) REFERENCES authors(matricule) ON DELETE SET NULL
);

INSERT INTO users (login, password, role) VALUES ('admin@isga.ma', 'admin123', 'Admin');
INSERT INTO users (login, password, role) VALUES ('visitor@isga.ma', 'visitor123', 'Visiteur');
