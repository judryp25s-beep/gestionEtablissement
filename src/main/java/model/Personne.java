package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Date;

public class Personne {
    private String nom, prenom, lieuNaiss, genre, idPersonne;

    private Date dateNaiss;

    public Personne() {
    }

    public Personne(String nom, String prenom, String lieuNaiss, String genre, Date dateNaiss) {
        this.nom = nom;
        this.prenom = prenom;
        this.lieuNaiss = lieuNaiss;
        this.genre = genre;
        this.dateNaiss = dateNaiss;
    }

    public void savePersonne(Connection c) throws Exception {
        PreparedStatement pst = null;
        ResultSet rs = null;
        try {
            c.setAutoCommit(false);

            String sql = "INSERT INTO t_personne(nom, prenom, datenaiss, lieunaiss, genre) VALUES (?, ?, ?, ?, ?)";
            pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

            pst.setString(1, this.getNom());
            pst.setString(2, this.getPrenom());
            pst.setDate(3, new java.sql.Date(this.getDateNaiss().getTime()));
            pst.setString(4, this.getLieuNaiss());
            pst.setString(5, this.getGenre());

            pst.executeUpdate();

            rs = pst.getGeneratedKeys();
            if (rs.next()) {
                this.setIdPersonne(rs.getString(1));
            } else {
                throw new Exception("Erreur lors de l'insertion de la personne");
            }
        } catch (Exception e) {
            // e.printStackTrace();
            throw e;
        }
    }

    public void deletePersonne(Connection c) throws Exception {
        try (PreparedStatement pst = c.prepareStatement(
                "DELETE FROM t_personne WHERE id_personne = ?")) {
            String idPersonne = this.getIdPersonne();
            pst.setString(1, idPersonne);
            if (pst.executeUpdate() != 1) {
                throw new IllegalArgumentException("Aucune personne trouvée pour cet identifiant");
            }
        }
    }

    public void initPersonne(ResultSet rs) throws Exception {
        this.setIdPersonne(rs.getString("id_personne"));
        this.setNom(rs.getString("nom"));
        this.setPrenom(rs.getString("prenom"));
        this.setLieuNaiss(rs.getString("lieunaiss"));
        this.setDateNaiss(rs.getDate("datenaiss"));
        this.setGenre(rs.getString("genre"));
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getLieuNaiss() {
        return lieuNaiss;
    }

    public void setLieuNaiss(String lieuNaiss) {
        this.lieuNaiss = lieuNaiss;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public Date getDateNaiss() {
        return dateNaiss;
    }

    public void setDateNaiss(Date dateNaiss) {
        this.dateNaiss = dateNaiss;
    }

    public String getIdPersonne() {
        return this.idPersonne;
    }

    public void setIdPersonne(String idPersonne) {
        this.idPersonne = idPersonne;
    }
}