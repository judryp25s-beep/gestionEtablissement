package model;

import java.sql.*;
import java.util.Date;
import java.util.Vector;
import util.UtilDB;

public class Enseignant extends Personne {
    String idEnseignant;

    public Enseignant() {
        super();
    }

    public Enseignant(String nom, String prenom, String lieuNaiss, String genre, Date dateNaiss) {
        super(nom, prenom, lieuNaiss, genre, dateNaiss);
    }

    public void save() throws Exception {
        Connection c = null;
        ResultSet rs = null;
        PreparedStatement pst = null;
        try {
            c = UtilDB.getConnection();
            c.setAutoCommit(false);
            this.savePersonne(c);

            String sql = "INSERT INTO t_enseignant(id_personne) VALUES (?)";
            pst = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pst.setString(1, this.getIdPersonne());

            pst.executeUpdate();
            rs = pst.getGeneratedKeys();
            if (rs.next()) {
                this.setIdEnseignant(rs.getString(1));
            } else {
                throw new Exception("Erreur lors de l'insertion de l'enseignant");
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

    public static Vector<Enseignant> getAll() throws Exception {
        Vector<Enseignant> enseignants = new Vector<>();
        String sql = "SELECT * FROM v_enseignant ORDER BY id_enseignant";

        try (Connection c = UtilDB.getConnection();
                PreparedStatement pst = c.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()) {
            while (rs.next()) {
                Enseignant enseignant = new Enseignant();
                enseignant.initEnseignant(rs);
                enseignants.add(enseignant);
            }
        }
        return enseignants;
    }

    public boolean findById() throws Exception {
        if (idEnseignant == null) {
            throw new IllegalStateException("L'identifiant de l'enseignant n'est pas renseigné");
        }

        String sql = "SELECT * FROM v_enseignant WHERE id_enseignant = ?";
        try (Connection c = UtilDB.getConnection();
                PreparedStatement pst = c.prepareStatement(sql)) {
            pst.setString(1, idEnseignant);
            try (ResultSet rs = pst.executeQuery()) {
                if (!rs.next()) {
                    return false;
                }
                initEnseignant(rs);
                return true;
            }
        }
    }

    public void delete() throws Exception {
        if (idEnseignant == null) {
            throw new IllegalStateException("L'identifiant de l'enseignant n'est pas renseigné");
        }

        try (Connection c = UtilDB.getConnection()) {
            boolean autoCommit = c.getAutoCommit();
            c.setAutoCommit(false);
            try {
                String idPersonne;
                String selectSql = "SELECT id_personne FROM t_enseignant WHERE id_enseignant = ?";
                try (PreparedStatement pst = c.prepareStatement(selectSql)) {
                    pst.setString(1, idEnseignant);
                    try (ResultSet rs = pst.executeQuery()) {
                        if (!rs.next()) {
                            throw new IllegalArgumentException("Aucun enseignant trouvé pour cet identifiant");
                        }
                        idPersonne = rs.getString("id_personne");
                        this.setIdPersonne(idPersonne);
                    }
                }

                String deleteEnseignantSql = "DELETE FROM t_enseignant WHERE id_enseignant = ?";
                try (PreparedStatement pst = c.prepareStatement(deleteEnseignantSql)) {
                    pst.setString(1, idEnseignant);
                    if (pst.executeUpdate() != 1) {
                        throw new IllegalArgumentException("Aucun enseignant trouvé pour cet identifiant");
                    }
                }

                this.deletePersonne(c);

                c.commit();
            } catch (Exception e) {
                try {
                    c.rollback();
                } catch (SQLException rollbackError) {
                    e.addSuppressed(rollbackError);
                }
                throw e;
            } finally {
                c.setAutoCommit(autoCommit);
            }
        }
    }

    private void initEnseignant(ResultSet rs) throws Exception {
        super.init(rs);
        setIdPersonne(rs.getString("id_personne"));
        setIdEnseignant(rs.getString("id_enseignant"));
    }

    public String getIdEnseignant() {
        return idEnseignant;
    }

    public void setIdEnseignant(String idEnseignant) {
        this.idEnseignant = idEnseignant;
    }
}