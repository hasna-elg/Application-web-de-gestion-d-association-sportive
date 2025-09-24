<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion des Adhérents</title>
    
    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    
    <!-- Font Awesome -->
    <link href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css" rel="stylesheet">
    
    <!-- CSS Personnalisé -->
    <link rel="stylesheet" href="styleA.css">
</head>
<body>
     <div class="container mt-3">
    <a href="index.jsp" class="btn btn-secondary mb-3">
        <i class="fas fa-arrow-left me-2"></i>Retour à l'accueil
    </a>
</div>
     
    <div class="container-fluid px-4 py-4">
        <div class="row mb-4">
            <div class="col-12">
                <h1 class="text-center text-primary">
                    <i class="fas fa-users me-2"></i>Gestion des Adhérents
                </h1>
            </div>
        </div>
        
        <!-- Formulaire Adhérent -->
        <div class="row mb-4">
            <div class="col-12">
                <div class="section-container form-section">
                    <div class="section-header">
                        <i class="fas fa-user-plus"></i>
                        <h2>${adherentToEdit != null ? 'Modifier' : 'Ajouter'} un Adhérent</h2>
                    </div>
                    
                    <form action="adherents" method="post" class="needs-validation" novalidate>
                        <input type="hidden" name="_method" value="${adherentToEdit != null ? 'update' : ''}">
                        <input type="hidden" name="id" value="${adherentToEdit != null ? adherentToEdit.id : ''}">
                        
                        <div class="row">
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Nom</label>
                                <input type="text" class="form-control" name="nom" 
                                       value="${adherentToEdit != null ? adherentToEdit.nom : ''}" required>
                            </div>
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Prénom</label>
                                <input type="text" class="form-control" name="prenom" 
                                       value="${adherentToEdit != null ? adherentToEdit.prenom : ''}" required>
                            </div>
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Date de Naissance</label>
                                <input type="date" class="form-control" name="dateNaissance" 
                                       value="${adherentToEdit != null ? adherentToEdit.dateNaissance : ''}" required>
                            </div>
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Email</label>
                                <input type="email" class="form-control" name="email" 
                                       value="${adherentToEdit != null ? adherentToEdit.email : ''}" required>
                            </div>
                        </div>
                        
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label class="form-label">Adresse</label>
                                <input type="text" class="form-control" name="adresse" 
                                       value="${adherentToEdit != null ? adherentToEdit.adresse : ''}" required>
                            </div>
                            <div class="col-md-2 mb-3">
                                <label class="form-label">Code Postal</label>
                                <input type="text" class="form-control" name="codePostal" 
                                       value="${adherentToEdit != null ? adherentToEdit.codePostal : ''}" required>
                            </div>
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Ville</label>
                                <input type="text" class="form-control" name="ville" 
                                       value="${adherentToEdit != null ? adherentToEdit.ville : ''}" required>
                            </div>
                            <div class="col-md-3 mb-3">
                                <label class="form-label">Téléphone</label>
                                <input type="tel" class="form-control" name="telephone" 
                                       value="${adherentToEdit != null ? adherentToEdit.telephone : ''}" required>
                            </div>
                        </div>
                        
                        <div class="row">
                            <div class="col-md-4 mb-3">
                                <label class="form-label">Date Paiement Cotisation</label>
                                <input type="date" class="form-control" name="datePaiementCotisation" 
                                       value="${adherentToEdit != null ? adherentToEdit.datePaiementCotisation : ''}" required>
                            </div>
                            <div class="col-md-4 mb-3">
                                <label class="form-label">Groupe</label>
                                <select class="form-select" name="groupeId" required>
                                    <c:forEach items="${groupes}" var="groupe">
                                        <option value="${groupe.id}" ${adherentToEdit != null && groupe.id == adherentToEdit.groupe.id ? 'selected' : ''}>
                                            ${groupe.nom}
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                            <div class="col-md-4 mb-3 d-flex align-items-end">
                                <button type="submit" class="btn btn-primary w-100">
                                    <i class="fas fa-save me-2"></i>
                                    ${adherentToEdit != null ? 'Modifier' : 'Ajouter'}
                                </button>
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>
        
        <!-- Liste Adhérents -->
        <div class="row">
            <div class="col-12">
                <div class="section-container table-section">
                    <div class="section-header">
                        <i class="fas fa-list"></i>
                        <h2>Liste des Adhérents</h2>
                    </div>
                    
                    <div class="table-responsive">
                        <table class="table table-hover">
                            <thead class="table-light">
                                <tr>
                                    <th>ID</th>
                                    <th>Nom</th>
                                    <th>Prénom</th>
                                    <th>Email</th>
                                    <th>Date de Naissance</th>
                                    <th>Adresse</th>
                                    <th>Code Postal</th>
                                    <th>Ville</th>
                                    <th>Téléphone</th>
                                    <th>Date Paiement Cotisation</th>
                                    <th>Groupe</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach items="${adherents}" var="adherent">
                                    <tr>
                                        <td>${adherent.id}</td>
                                        <td>${adherent.nom}</td>
                                        <td>${adherent.prenom}</td>
                                        <td>${adherent.email}</td>
                                        <td>${adherent.dateNaissance}</td>
                                        <td>${adherent.adresse}</td>
                                        <td>${adherent.codePostal}</td>
                                        <td>${adherent.ville}</td>
                                        <td>${adherent.telephone}</td>
                                        <td>${adherent.datePaiementCotisation}</td>
                                        <td>${adherent.groupe.nom}</td>
                                        <td class="action-buttons">
                                            <form action="adherents" method="get" class="d-inline">
                                                <input type="hidden" name="editId" value="${adherent.id}">
                                                <button type="submit" class="btn btn-sm btn-warning">
                                                    <i class="fas fa-edit"></i>
                                                </button>
                                            </form>
                                            <form action="adherents" method="post" class="d-inline">
                                                <input type="hidden" name="_method" value="delete">
                                                <input type="hidden" name="id" value="${adherent.id}">
                                                <button type="submit" class="btn btn-sm btn-danger">
                                                    <i class="fas fa-trash"></i>
                                                </button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    
    <!-- JavaScript personnalisé -->
    <script src="chemin/vers/votre/script.js"></script>
</body>
</html>
