-- DATABASE etabs

CREATE OR REPLACE TABLE t_personne(
    id_personne INT PRIMARY KEY AUTO_INCREMENT,
    nom VARCHAR(50),
    prenom VARCHAR(100),
    genre ENUM("M", "F"),
    datenaiss DATE,
    lieunaiss VARCHAR(50)
);


CREATE OR REPLACE TABLE t_enseignant(
    id_enseignant INT PRIMARY KEY AUTO_INCREMENT,
    id_personne INT REFERENCES t_personne(id_personne)
);

CREATE OR REPLACE VIEW v_enseignant AS
    SELECT t_personne.*, t_enseignant.id_enseignant id_enseignant
    FROM t_personne
    JOIN t_enseignant ON t_enseignant.id_personne = t_personne.id_personne;

INSERT INTO t_personne(nom, prenom, datenaiss, lieunaiss, genre) VALUES 
("nom1", "prenom1", "1980-01-01", "here", "M"),
("nom2", "prenom2", "1980-01-01", "here", "F"),
("nom3", "prenom3", "1980-01-01", "here", "F");

INSERT INTO t_enseignant(id_personne) VALUES
(1), (2), (3);