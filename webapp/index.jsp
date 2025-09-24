<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Accueil - Association Sportive</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    
    <!-- CSS Personnalisé -->
    <link rel="stylesheet" href="styleI.css">
</head>
<body>
    <div class="container">
        <div class="jumbotron text-center">
            <h1 class="display-4">
                <i class="fas fa-running me-3"></i>
                Association Sportive
            </h1>
            <p class="lead">Bienvenue dans notre application de gestion</p>
            <hr class="my-4">
            <p>Choisissez une option pour commencer :</p>
            <a href="adherents" class="btn btn-primary btn-lg btn-custom">
                <i class="fas fa-users me-2"></i>
                Gestion des Adhérents
            </a>
            <a href="groupes" class="btn btn-success btn-lg btn-custom">
                <i class="fas fa-layer-group me-2"></i>
                Gestion des Groupes
            </a>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <footer class="footer mt-auto py-3 bg-light text-center">
        <div class="container">
            <span class="text-muted">
                <i class="fas fa-laptop-code me-2"></i>
                Créé par <b>Kaoutar & Hasna</b> - © 2025 Association Sportive
            </span>
        </div>
    </footer>
    
    
</body>
</html>
