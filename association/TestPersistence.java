package com.association;

import com.association.model.Adherent;
import com.association.model.Groupe;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TestPersistence {
    public static void main(String[] args) {
        // Configure Hibernate avec le fichier persistence.xml
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("associationPU");
        EntityManager em = emf.createEntityManager();

        try {
            // Démarre une transaction
            em.getTransaction().begin();

            // Crée un nouveau groupe
            Groupe groupe = new Groupe();
            groupe.setNom("Débutants");
            em.persist(groupe); // Enregistre le groupe

            // Crée un nouvel adhérent
            Adherent adherent = new Adherent();
            adherent.setNom("Dupont");
            adherent.setPrenom("Jean");
            adherent.setEmail("jean.dupont@example.com");
            adherent.setGroupe(groupe); // Associe cet adhérent au groupe
            em.persist(adherent); // Enregistre l'adhérent

            // Confirme la transaction
            em.getTransaction().commit();
            System.out.println("Données ajoutées avec succès !");
        } catch (Exception e) {
            em.getTransaction().rollback(); // Annule la transaction en cas d'erreur
            e.printStackTrace();
        } finally {
            em.close();
            emf.close();
        }
    }
}
