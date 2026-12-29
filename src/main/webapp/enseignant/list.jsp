<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="model.*"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.sql.*"%>
<%
    Vector<Enseignant> listeEnseignant = (Vector<Enseignant>) request.getAttribute("liste");
%>


<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste de enseignant</title>
    <link rel="stylesheet" href="https://unpkg.com/leaflet@1.9.4/dist/leaflet.css" >
    <link rel="stylesheet" href="style.css">


     <script defer>
     // Envoie la demande de suppression au servlet.

        async function supprimer(id) {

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
            const enseignant = document.getElementById("enseignant-"+id);
            if (enseignant) enseignant.remove();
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
</head>

<body>
    <style>
    td {
        padding: 10px;
    }
    </style>
    <h1>ETU 00 50 27</h1>
    <div>
        <h1>Liste des enseignants</h1>
        <table border="1" style="border-collapse: collapse;">
            <thead>
                <tr>
                    <th>id</th>
                    <th>Nom</th>
                    <th>Prenom</th>
                    <th>genre</th>
                    <th colspan="2">Action</th>
                </tr>

            </thead>
            <tbody>

                <%  
                for (int i = 0; i < listeEnseignant.size(); i++) {
                    Enseignant C = listeEnseignant.get(i);   
                %>
                    <tr id="enseignant-<% out.print(C.getIdEnseignant()); %>">
                        <td><% out.print(C.getIdEnseignant()); %></td>
                        <td><% out.print(C.getNom()); %></td>
                        <td><% out.print(C.getPrenom()); %></td>
                        <td><% out.print(C.getGenre().equals("F") ? "Féminin" : (C.getGenre().equals("M") ? "Masculin" : "Inconnu")); %></td>
                        <td><a href="enseignant?id=<% out.print(C.getIdEnseignant());%>&action=F">🔍</a></td>
                        <td onclick="supprimer(<% out.print(C.getIdEnseignant()); %>)">❌</td>
                    </tr>

        
                <% } %>
            </tbody>
        </table>
        <p><a href="enseignant?action=S">Ajouter un enseignant</a></p>
    </div>
</body>
</html>