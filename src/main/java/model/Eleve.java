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

    public Eleve(String idEleve, String nom, String prenom, String lieuNaiss, String genre, Date dateNaiss) {
        this.setIdEleve(idEleve);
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

    public static Vector<Eleve> getAll() throws Exception {
        Connection C = null;
        PreparedStatement pst = null;
        try {
            C = UtilDB.getConnection();
            String sql = "SELECT * FROM v_eleve ORDER BY id_eleve";
            pst = C.prepareStatement(sql);
            ResultSet rs = pst.executeQuery();

            Vector<Eleve> eleves = new Vector<>();

            String nom, prenom, lieuNaiss, genre, idEleve;
            Date dateNaiss;

            while (rs.next()) {
                idEleve = rs.getString("id_eleve");
                nom = rs.getString("nom");
                prenom = rs.getString("prenom");
                dateNaiss = rs.getDate("dateNaiss");
                lieuNaiss = rs.getString("lieuNaiss");
                genre = rs.getString("genre");

                Eleve eleve = new Eleve(idEleve, nom, prenom, lieuNaiss, genre, dateNaiss);

                eleves.add(eleve);

            }

            return eleves;

        } catch (Exception e) {
            throw e;
        } finally {
            if (C != null) {
                C.close();
            }
            if (pst != null) {
                pst.close();
            }
        }

    }

    public void findById() throws Exception {
        Connection C = null;
        PreparedStatement pst = null;

        try {
            C = UtilDB.getConnection();
            String sql = "SELECT * FROM v_eleve WHERE id_eleve = ?";
            pst = C.prepareStatement(sql);
            pst.setString(1, this.getIdEleve());

            ResultSet rs = pst.executeQuery();

            String nom, prenom, lieuNaiss, genre, idEleve;
            Date dateNaiss;

            if (rs.next()) {
                idEleve = rs.getString("id_eleve");
                nom = rs.getString("nom");
                prenom = rs.getString("prenom");
                dateNaiss = rs.getDate("dateNaiss");
                lieuNaiss = rs.getString("lieuNaiss");
                genre = rs.getString("genre");

                this.setIdEleve(idEleve);
                this.setNom(nom);
                this.setPrenom(prenom);
                this.setDateNaiss(dateNaiss);
                this.setLieuNaiss(lieuNaiss);
                this.setLieuNaiss(lieuNaiss);
                this.setGenre(genre);

            }

        } catch (Exception e) {
            // e.printStackTrace();
            throw e;
        } finally {
            if (C != null) {
                C.close();
            }
            if (pst != null) {
                pst.close();
            }
        }
    }

    public void delete() throws Exception {
        Connection C = null;
        PreparedStatement pst = null;
        try {
            C = UtilDB.getConnection();
            C.setAutoCommit(false);

            String selectSql = "SELECT id_personne FROM t_eleve WHERE id_eleve = ?";
            pst = C.prepareStatement(selectSql);
            pst.setString(1, this.getIdEleve());
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                String idPersonne = rs.getString("id_personne");
                this.setIdPersonne(idPersonne);
            } else {
                throw new Exception("Eleve introuvable");
            }

            String sql = "DELETE FROM t_eleve WHERE  id_eleve = ?";
            pst = C.prepareStatement(sql);

            pst.setString(1, this.getIdEleve());
            pst.executeUpdate();

            pst.execute();
            this.deletePersonne(C);
            C.commit();

        } catch (Exception e) {
            // e.printStackTrace();
            if (C != null) {
                C.rollback();
            }
            throw e;

        } finally {
            if (C != null) {
                C.close();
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
