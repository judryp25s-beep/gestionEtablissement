package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import java.sql.Date;
import java.time.LocalDate;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.Vector;
import model.*;

public class EnseignantServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
    res.setCharacterEncoding("UTF-8");
        PrintWriter out = res.getWriter();
        String action = req.getParameter("action");
        String id = req.getParameter("id");

        try {
            if ("D".equals(action)) {
                res.setContentType("application/json");
                if (id == null) {
                    out.print("{\"erreur\": true, \"message\": \"Identifiant de l'enseignant manquant.\"}");
                    return;
                }
                Enseignant e = new Enseignant();
                try {

                    e.setIdEnseignant(id);
                    e.delete();
                    out.print("{\"erreur\" : false, \"message\" : \"Enseignant #" + escapeJson(id) + " supprimé avec succès.\" }");
                } catch (Exception ex) {   
                    out.print("{\"erreur\" : true, \"message\" : \"" + escapeJson(ex.toString()) + "\" }");
                }
                return;
            }

            String nom, prenom, lieuNaiss, dateNaissStr, genre;
            Date dateNaiss;

            nom = req.getParameter("nom");
            prenom = req.getParameter("prenom");
            lieuNaiss = req.getParameter("lieuNaiss");
            dateNaissStr = req.getParameter("dateNaiss");
            genre = req.getParameter("genre");
            dateNaiss = Date.valueOf(LocalDate.parse(dateNaissStr));

            Enseignant e = new Enseignant(nom, prenom, lieuNaiss, genre, dateNaiss);
            e.save();
            out.print("Saved !!!");
        } catch (Exception e) {
            out.println(e.toString());
            out.println(e.getLocalizedMessage());
        }

    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\r", "\\r")
                .replace("\n", "\\n")
                .replace("\t", "\\t");
    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
        PrintWriter out = res.getWriter();

        String action = req.getParameter("action");
        String idEnseignant = req.getParameter("id");

        try {
            if (action != null && action.equals("S")) {

                RequestDispatcher dispat = req.getRequestDispatcher("enseignant/form.jsp");
                dispat.forward(req, res);

            } else if (action == null) {
                Vector<Enseignant> le = Enseignant.getAll();
                req.setAttribute("liste", le);
                RequestDispatcher dispat = req.getRequestDispatcher("enseignant/list.jsp");
                dispat.forward(req, res);

            } else if ("F".equals(action) && idEnseignant != null) {
                Enseignant e = new Enseignant();
                e.setIdEnseignant(idEnseignant);
                if (!e.findById())
                    throw new Exception("Enseignant#" + idEnseignant + " non trouvé");
                req.setAttribute("enseignant", e);
                RequestDispatcher dispat = req.getRequestDispatcher("enseignant/fiche.jsp");
                dispat.forward(req, res);
            } else if ("A".equals(action) && idEnseignant != null) {
                Enseignant e = new Enseignant();
                e.setIdEnseignant(idEnseignant);
                e.findById();
                ObjectMapper om = new ObjectMapper();
                String json = om.writeValueAsString(e);
                res.setContentType("application/json");
                out.print(json);
            }

        } catch (Exception e) {
            out.println(e.toString());
            out.println(e.getLocalizedMessage());

        }

    }
}
