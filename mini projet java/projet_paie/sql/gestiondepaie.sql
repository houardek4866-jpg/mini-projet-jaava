CREATE DATABASE IF NOT EXISTS gestion_paie;
USE gestion_paie;
CREATE TABLE IF NOT EXISTS employes (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    departement VARCHAR(50),
    date_embauche DATE,
    type VARCHAR(10) NOT NULL,         
    salaire_base DOUBLE DEFAULT 0,    
    prime_performance DOUBLE DEFAULT 0, 
    taux_horaire DOUBLE DEFAULT 0,     
    heures_travaillees DOUBLE DEFAULT 0 
);


INSERT INTO employes (nom, email, departement, date_embauche, type, salaire_base, prime_performance)
VALUES ('Karima Idrissi', 'kariam@test.ma', 'IT', '2019-03-15', 'FIXE', 6000.0, 1000.0);
INSERT INTO employes (nom, email, departement, date_embauche, type, salaire_base, prime_performance)
VALUES ('Sarae Benali', 'sarae@test.ma', 'RH', '2021-06-01', 'FIXE', 4500.0, 500.0);
INSERT INTO employes (nom, email, departement, date_embauche, type, taux_horaire, heures_travaillees)
VALUES ('Youssef El Amrani', 'youssef@test.ma', 'Logistique', '2022-09-10', 'HORAIRE', 45.0, 190.0);
INSERT INTO employes (nom, email, departement, date_embauche, type, taux_horaire, heures_travaillees)
VALUES ('Nadia Cherkaoui', 'nadia@test.ma', 'IT', '2023-01-20', 'HORAIRE', 55.0, 160.0);


