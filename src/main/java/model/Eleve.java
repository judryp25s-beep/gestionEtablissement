package model;

import java.sql.*;
import java.util.Date;
import java.util.Vector;
import util.UtilDB;

public class Eleve extends Personne {
    String idEleve;

    public Eleve() {
        
    }

    public Eleve(String nom, String prenom, String lieuNaiss, String genre, Date dateNaiss) {
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setLieuNaiss(lieuNaiss);
        this.setGenre(genre);
        this.setDateNaiss(dateNaiss);   
    }

    public void save() throws Exception {
        Connection c = null;
        ResultSet rs = null;
        PreparedStatement pst = null;
        try {
            c = UtilDB.getConnection();
            c.setAutoCommit(false);
            this.savePersonne(c);

            String sql = "INSERT INTO t_eleve(id_personne) VALUES (?)";
            pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, this.getIdPersonne());

            pst.executeUpdate();
            rs = pst.getGeneratedKeys();
            if (rs.next()) {
                this.setIdEleve(rs.getString(1));
            } else {
                throw new Exception("Erreur lors de l'insertion de l'élève");
            }
            c.commit();
        } catch (Exception e) {
            // e.printStackTrace();
            if (c != null) {
                c.rollback();
            }
            throw e;
        } finally {
            if (c != null) {
                c.close();
            }
            if (pst != null) {
                pst.close();
            }
        }
    }

    public String getIdEleve() {
        return idEleve;
    }

    public void setIdEleve(String idEleve) {
        this.idEleve = idEleve;
    }
}