<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Formulaire d'enseignant</title>
</head>
<body>
    <h1>ETU 00 50 27</h1>
    <form action="enseignant" method="post">
        <h1>Formulaire d'enregistrement d'enseignant</h1>
        <p>Nom: <input type="text" name="nom" id="nom"></p>
        <p>Prenom: <input type="text" name="prenom" id="prenom"></p>
        <p>Genre: 
            <select name="genre" id="genre">
                <option value="">-- Choisir le genre --</option>
                <option value="M">Masculin</option>
                <option value="F">Féminin</option>
            </select>
        </p>
        <p>Date de naissance: <input type="date" name="dateNaiss" id="dateNaiss"></p>
        <p>Lieu de naissance: <input type="text" name="lieuNaiss" id="lieuNaiss"></p>
        <p>Adresse: <input type="text" name="adresse" id="adresse"></p>
        <input type="submit" value="Envoyer">

    </form>
    
</body>
</html>