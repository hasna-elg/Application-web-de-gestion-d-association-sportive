package com.association.controller;

import com.association.model.Adherent;
import com.association.model.Groupe;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@WebServlet("/adherents")
public class AdherentController extends HttpServlet {

    private EntityManagerFactory emf;

    @Override
    public void init() throws ServletException {
        emf = Persistence.createEntityManagerFactory("associationPU");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EntityManager em = emf.createEntityManager();

        try {
            // Vérifier si une modification est demandée
            String idParam = req.getParameter("editId");
            if (idParam != null && !idParam.isEmpty()) {
                Long adherentId = Long.parseLong(idParam);
                Adherent adherent = em.find(Adherent.class, adherentId);
                if (adherent == null) {
                    throw new ServletException("L'adhérent avec l'ID " + adherentId + " n'existe pas.");
                }
                req.setAttribute("adherentToEdit", adherent);
            }

            // Récupérer la liste des adhérents
            List<Adherent> adherents = em.createQuery("SELECT a FROM Adherent a", Adherent.class).getResultList();
            req.setAttribute("adherents", adherents);

            // Récupérer la liste des groupes
            List<Groupe> groupes = em.createQuery("SELECT g FROM Groupe g", Groupe.class).getResultList();
            req.setAttribute("groupes", groupes);

            req.getRequestDispatcher("/adherents.jsp").forward(req, resp);
        } finally {
            em.close();
        }
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EntityManager em = emf.createEntityManager();

        try {
            // Début de la transaction
            em.getTransaction().begin();

            // Vérifier si une action spécifique est demandée (ajout, suppression ou modification)
            String method = req.getParameter("_method");

            if ("delete".equalsIgnoreCase(method)) {
                // Suppression d'un adhérent
                String adherentIdParam = req.getParameter("id");
                if (adherentIdParam == null || adherentIdParam.isEmpty()) {
                    throw new ServletException("L'ID de l'adhérent est manquant pour la suppression.");
                }

                Long adherentId = Long.parseLong(adherentIdParam);
                Adherent adherent = em.find(Adherent.class, adherentId);

                if (adherent == null) {
                    throw new ServletException("L'adhérent avec l'ID " + adherentId + " n'existe pas.");
                }

                em.remove(adherent); // Supprimer l'adhérent
                em.getTransaction().commit();
                resp.sendRedirect("adherents");
                return;

            } else if ("update".equalsIgnoreCase(method)) {
                // Modification d'un adhérent existant
                String adherentIdParam = req.getParameter("id");
                if (adherentIdParam == null || adherentIdParam.isEmpty()) {
                    throw new ServletException("L'ID de l'adhérent est manquant pour la modification.");
                }

                Long adherentId = Long.parseLong(adherentIdParam);
                Adherent adherent = em.find(Adherent.class, adherentId);

                if (adherent == null) {
                    throw new ServletException("L'adhérent avec l'ID " + adherentId + " n'existe pas.");
                }

                // Mise à jour des informations
                adherent.setNom(req.getParameter("nom"));
                adherent.setPrenom(req.getParameter("prenom"));
                adherent.setEmail(req.getParameter("email"));
                adherent.setVille(req.getParameter("ville"));
                adherent.setCodePostal(req.getParameter("codePostal"));
                adherent.setAdresse(req.getParameter("adresse"));
                adherent.setTelephone(req.getParameter("telephone"));
                adherent.setDatePaiementCotisation(LocalDate.parse(req.getParameter("datePaiementCotisation"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                adherent.setDateNaissance(LocalDate.parse(req.getParameter("dateNaissance"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));

                // Récupérer et valider le groupe
                String groupeIdParam = req.getParameter("groupeId");
                if (groupeIdParam == null || groupeIdParam.isEmpty()) {
                    throw new ServletException("L'ID du groupe est manquant pour la modification.");
                }

                Long groupeId = Long.parseLong(groupeIdParam);
                Groupe groupe = em.find(Groupe.class, groupeId);
                if (groupe == null) {
                    throw new ServletException("Le groupe avec l'ID " + groupeId + " n'existe pas.");
                }
                adherent.setGroupe(groupe);

                em.merge(adherent); // Sauvegarder les modifications
                em.getTransaction().commit();
                resp.sendRedirect("adherents");
                return;
            }

            // Par défaut, gérer l'ajout d'un nouvel adhérent
            String groupeIdParam = req.getParameter("groupeId");
            if (groupeIdParam == null || groupeIdParam.isEmpty()) {
                throw new ServletException("L'ID du groupe est manquant pour l'ajout.");
            }

            Long groupeId = Long.parseLong(groupeIdParam);
            Groupe groupe = em.find(Groupe.class, groupeId);
            if (groupe == null) {
                throw new ServletException("Le groupe avec l'ID " + groupeId + " n'existe pas.");
            }

            // Récupérer les données du formulaire pour un nouvel adhérent
            Adherent adherent = new Adherent();
            adherent.setNom(req.getParameter("nom"));
            adherent.setPrenom(req.getParameter("prenom"));
            adherent.setEmail(req.getParameter("email"));
            adherent.setVille(req.getParameter("ville"));
            adherent.setCodePostal(req.getParameter("codePostal"));
            adherent.setAdresse(req.getParameter("adresse"));
            adherent.setTelephone(req.getParameter("telephone"));
            adherent.setDatePaiementCotisation(LocalDate.parse(req.getParameter("datePaiementCotisation"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            adherent.setDateNaissance(LocalDate.parse(req.getParameter("dateNaissance"), DateTimeFormatter.ofPattern("yyyy-MM-dd")));
            adherent.setGroupe(groupe);

            em.persist(adherent); // Enregistrer le nouvel adhérent
            em.getTransaction().commit();

            // Rediriger vers la liste des adhérents
            resp.sendRedirect("adherents");

        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new ServletException("Erreur lors de l'opération sur l'adhérent : " + e.getMessage(), e);
        } finally {
            em.close();
        }
    }

    @Override
    public void destroy() {
        if (emf != null) {
            emf.close();
        }
    }
}
