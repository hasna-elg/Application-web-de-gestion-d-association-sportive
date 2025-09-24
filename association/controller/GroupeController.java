package com.association.controller;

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
import java.util.List;

@WebServlet("/groupes")
public class GroupeController extends HttpServlet {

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
            String editId = req.getParameter("editId");
            if (editId != null && !editId.isEmpty()) {
                Long groupeId = Long.parseLong(editId);
                Groupe groupe = em.find(Groupe.class, groupeId);
                if (groupe == null) {
                    throw new ServletException("Le groupe avec l'ID " + groupeId + " n'existe pas.");
                }
                req.setAttribute("groupeToEdit", groupe);
            }

            // Récupérer la liste des groupes
            List<Groupe> groupes = em.createQuery("SELECT g FROM Groupe g", Groupe.class).getResultList();
            req.setAttribute("groupes", groupes);

            req.getRequestDispatcher("/groupes.jsp").forward(req, resp);
        } finally {
            em.close();
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Vérifier l'action (ajout, modification, suppression)
            String method = req.getParameter("_method");
            if ("delete".equals(method)) {
                // Suppression d'un groupe
                Long groupeId = Long.parseLong(req.getParameter("id"));
                Groupe groupe = em.find(Groupe.class, groupeId);

                if (groupe == null) {
                    throw new ServletException("Le groupe avec l'ID " + groupeId + " n'existe pas.");
                }

                em.remove(groupe); // Supprimer le groupe
                em.getTransaction().commit();
                resp.sendRedirect("groupes");
                return;
            } else if ("update".equals(method)) {
                // Modification d'un groupe existant
                Long groupeId = Long.parseLong(req.getParameter("id"));
                Groupe groupe = em.find(Groupe.class, groupeId);

                if (groupe == null) {
                    throw new ServletException("Le groupe avec l'ID " + groupeId + " n'existe pas.");
                }

                // Mise à jour des informations
                groupe.setNom(req.getParameter("nom"));
                em.merge(groupe); // Sauvegarder les modifications
                em.getTransaction().commit();
                resp.sendRedirect("groupes");
                return;
            }

            // Sinon, traiter comme un ajout
            Groupe groupe = new Groupe();
            groupe.setNom(req.getParameter("nom"));
            em.persist(groupe); // Ajouter le groupe
            em.getTransaction().commit();
            resp.sendRedirect("groupes");
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw new ServletException("Erreur lors de l'insertion, modification ou suppression du groupe", e);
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
