<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="model.*"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.sql.*"%>
<%
    Vector<Eleve> listeEleve = (Vector<Eleve>) request.getAttribute("liste");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Document</title>
     <script defer>
    
    
     // Fonction asynchrone : envoie le formulaire vers PHP avec fetch

        async function supprimer(id) {
            const confirmation = confirm("supprimer definitivement");
            
            if(confirmation == false){
                return 0;
                
            }
            
            const params = new URLSearchParams();
            params.append("id", id);
            params.append("action", "D");

        try {
         // Configuration et envoi de la requête
         const response = await fetch("eleve", {  //Js--->php
          method: "POST",
          body: params
        });
        
        
        // fetch ne signale pas les erreurs HTTP (404, 500) : on les teste nous-mêmes
        if (!response.ok) {
          throw new Error("Erreur HTTP " + response.status);
        }
        
        // Lecture de la réponse du serveur sous forme de texte
        const text = await response.text();   //   Js<-----php
        console.log("reponse: "+text);
        if(text == 1){
            const eleve = document.getElementById("eleve-"+id);
            eleve.remove();
        }
        else{
            alert("Erreur");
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
    <h1>ETU 00 49 49</h1>
    <div>
        <h1>Liste des eleves</h1>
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
                for (int i = 0; i < listeEleve.size(); i++) {
                    Eleve C = listeEleve.get(i);   
                %>
                    <tr id="eleve-<% out.print(C.getIdEleve()); %>">
                        <td><% out.print(C.getIdEleve()); %></td>
                        <td><% out.print(C.getNom()); %></td>
                        <td><% out.print(C.getPrenom()); %></td>
                        <td><% out.print(C.getGenre().equals("F") ? "Féminin" : (C.getGenre().equals("M") ? "Masculin" : "Inconnu")); %></td>
                        <td><a href="eleve?id=<% out.print(C.getIdEleve());%>&action=F">🔍</a></td>
                        <td onclick="supprimer(<% out.print(C.getIdEleve()); %>)">❌</td>

                    </tr>

        
                <% } %>
            </tbody>
        </table>
        <p><a href="eleve?action=S">Ajouter un eleve</a></p>
    </div>

</body>
</html>