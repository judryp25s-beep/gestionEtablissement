<%@ page import="model.*"%>

<%@ page import="java.util.Vector"%>
<%@ page import="java.sql.*"%>
<%
    Eleve info =(Eleve) request.getAttribute("eleve");

%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fiche  #<% out.print(info.getIdEleve()) ;%></title>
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
    <h1>ETU 00 49 49</h1>
    
    <h1>Fiche eleve</h1>
    <div class="fiche">
        <table id="fiche">
            <tr><td><b>Id</b> : </td><td><% out.print(info.getIdEleve()) ;%></td></tr>
            <tr><td><b>Nom</b> : </td><td><% out.print(info.getNom()) ;%></td></tr>
            <tr><td><b>Prenom</b> : </td><td><% out.print(info.getPrenom()) ;%></td></tr>
            <tr><td><b>Genre</b> : </td><td><% out.print(info.getGenre().equals("F") ? "Féminin" : (info.getGenre().equals("M") ? "Masculin" : "Inconnu")); %></td></tr>
            <tr><td><b>Date de naissance</b> : </td><td><% out.print(info.getDateNaiss()) ;%></td></tr>
            <tr><td><b>Lieu de naissance</b> : </td><td><% out.print(info.getLieuNaiss()) ;%></td></tr>
        </table>
    </div>

</body>
</html>