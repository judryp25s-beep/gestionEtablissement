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

CREATE OR REPLACE TABLE t_eleve(
    id_eleve INT PRIMARY KEY AUTO_INCREMENT,
    id_personne INT REFERENCES t_personne(id_personne)
)

;CREATE OR REPLACE VIEW v_enseignant AS
    SELECT t_personne.*, t_enseignant.id_enseignant id_enseignant
    FROM t_personne
    JOIN t_enseignant ON t_enseignant.id_personne = t_personne.id_personne;


CREATE OR REPLACE VIEW v_enseignant AS
    SELECT t_personne.*, t_enseignant.id_enseignant id_enseignant       
    FROM t_personne
    JOIN t_enseignant ON t_enseignant.id_personne = t_personne.id_personne;

CREATE OR REPLACE VIEW v_eleve AS
    SELECT t_personne.*, t_eleve.id_eleve id_eleve
    FROM t_personne
    JOIN t_eleve ON t_eleve.id_personne = t_personne.id_personne;

INSERT INTO t_personne(nom, prenom, datenaiss, lieunaiss, genre) VALUES 
("nom1", "prenom1", "1980-01-01", "here", "M"),
("nom2", "prenom2", "1980-01-01", "here", "F"),
("nom3", "prenom3", "1980-01-01", "here", "F"),
("nom4", "prenom4", "1980-01-01", "here", "M"),
("nom5", "prenom5", "1980-01-01", "here", "F"),
("nom6", "prenom6", "1980-01-01", "here", "M");

INSERT INTO t_enseignant(id_personne) VALUES
(1), (2), (3);

INSERT INTO t_eleve(id_personne) VALUES
(4), (5), (6);