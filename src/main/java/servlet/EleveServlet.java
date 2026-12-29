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
import model.*;

public class EleveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
    res.setCharacterEncoding("UTF-8");
        PrintWriter out = res.getWriter();

        try {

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
        } catch (Exception e) {
            out.println(e.toString());

        }


    }

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/plain");
        PrintWriter out = res.getWriter();

        String action = req.getParameter("action");

        if (action != null && action.equals("S")) {

            RequestDispatcher dispat = req.getRequestDispatcher("eleve/form.jsp");
            dispat.forward(req, res);

        }

    }
}
