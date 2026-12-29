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
import java.util.Vector;
import model.*;

public class EleveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
        res.setCharacterEncoding("UTF-8");
        PrintWriter out = res.getWriter();
        String action = req.getParameter("action");
        String id = req.getParameter("id");

        try {
            if (action != null && action.equals("D")) {
                Eleve e = new Eleve();
                e.setIdEleve(id);
                e.delete();
                out.print(1);
            } else {
                String nom, prenom, lieuNaiss, dateNaissStr, genre;
                Date dateNaiss;

                nom = req.getParameter("nom");
                prenom = req.getParameter("prenom");
                lieuNaiss = req.getParameter("lieuNaiss");
                dateNaissStr = req.getParameter("dateNaiss");
                genre = req.getParameter("genre");
                dateNaiss = Date.valueOf(LocalDate.parse(dateNaissStr));

                Eleve e = new Eleve(nom, prenom, lieuNaiss, genre, dateNaiss);
                e.save();
                out.print("Saved !!!");
            }
        } catch (Exception e) {
            out.println(e.toString());

        }

    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
        PrintWriter out = res.getWriter();

        String action = req.getParameter("action");
        String idEleve = req.getParameter("id");

        try {
            if (action != null && action.equals("S")) {

                RequestDispatcher dispat = req.getRequestDispatcher("eleve/form.jsp");
                dispat.forward(req, res);

            } else if (action != null && action.equals("F") && idEleve != null) {

                Eleve e = new Eleve();

                e.setIdEleve(idEleve);

                req.setAttribute("enseignant", e);
                e.findById();

                req.setAttribute("eleve", e);
                RequestDispatcher dispat = req.getRequestDispatcher("eleve/fiche.jsp");
                dispat.forward(req, res);

            } else {
                Vector<Eleve> le = Eleve.getAll();
                req.setAttribute("liste", le);
                RequestDispatcher dispat = req.getRequestDispatcher("eleve/list.jsp");
                dispat.forward(req, res);
            }

        } catch (Exception e) {
            out.println(e.toString());
            out.println(e.getLocalizedMessage());
        }

    }
}
