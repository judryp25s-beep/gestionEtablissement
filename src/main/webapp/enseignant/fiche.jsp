<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="model.*"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.sql.*"%>

<%
    Enseignant info =(Enseignant) request.getAttribute("enseignant");
    if (info == null) {
%>
    <script>
        alert("Erreur, enseignant est 'null'"); history.back();
    </script>
<%
    }
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche de enseignant #<% out.print(info.getIdEnseignant()) ;%></title>
</head>
<body>
    <style>
        table {
            border-collapse: collapse;
            padding-top: 1px;
            margin: 1px;
            margin-left: 20px;
        }
        
        td, th {
            padding: 5px;
            padding-left: 15px;
            padding-right: 15px;
            min-width: 50px;
        }

        button {
            margin: 20px;
        }
    </style>
    <h1>ETU 00 50 27</h1>
    <script defer>
        async function supprimer() {
            const id = <% out.print(info.getIdEnseignant()) ;%>;

            if (!confirm("Confirmer la supression de l'enseignant #"+id+" ?")) return;
            
            const params = new URLSearchParams();
            params.append("id", id);
            params.append("action", "D");

        try {
         const response = await fetch("enseignant", {
          method: "POST",
          body: params
        });
        
        if (!response.ok) {
          throw new Error("Erreur HTTP " + response.status);
        }
        
        const jsondata = await response.json();
        if(!jsondata.erreur){
            alert("Enseignant #" + id + " supprimé avec succès"); history.back();
        }
        else{
            alert("Erreur : " + jsondata.message);
        }

      } catch (error) {
        // Erreur réseau ou erreur HTTP levée plus haut
        alert("Oups ! Quelque chose s'est mal passé : " + error.message);
      }
    }


    </script>
    <h1>Fiche enseignant</h1>
    <div class="fiche">
        <table id="fiche">
            <tr><td><b>Id</b> : </td><td><% out.print(info.getIdEnseignant()) ;%></td></tr>
            <tr><td><b>Nom</b> : </td><td><% out.print(info.getNom()) ;%></td></tr>
            <tr><td><b>Prenom</b> : </td><td><% out.print(info.getPrenom()) ;%></td></tr>
            <tr><td><b>Genre</b> : </td><td><% out.print(info.getGenre().equals("F") ? "Féminin" : (info.getGenre().equals("M") ? "Masculin" : "Inconnu")); %></td></tr>
            <tr><td><b>Date de naissance</b> : </td><td><% out.print(info.getDateNaiss()) ;%></td></tr>
            <tr><td><b>Lieu de naissance</b> : </td><td><% out.print(info.getLieuNaiss()) ;%></td></tr>
        </table>
    </div>

    <button onclick="supprimer()">Supprimer</button>
</body>
</html>