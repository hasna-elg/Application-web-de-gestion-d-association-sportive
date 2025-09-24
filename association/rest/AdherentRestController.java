package com.association.rest;

import java.util.List;
import java.util.Optional;
import com.association.model.Adherent;
import com.association.repository.AdherentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/api/adherents")
public class AdherentRestController {

    @Autowired
    private AdherentRepository adherentRepository;

    @GetMapping
    public List<Adherent> getAllAdherents() {
        return adherentRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Adherent> getAdherentById(@PathVariable Long id) {
        return adherentRepository.findById(id);
    }

    @PostMapping
    public Adherent addAdherent(@RequestBody Adherent adherent) {
        return adherentRepository.save(adherent);
    }

    @PutMapping("/{id}")
    public Adherent updateAdherent(@PathVariable Long id, @RequestBody Adherent adherentDetails) {
        return adherentRepository.findById(id)
                .map(adherent -> {
                    adherent.setNom(adherentDetails.getNom());
                    adherent.setPrenom(adherentDetails.getPrenom());
                    adherent.setEmail(adherentDetails.getEmail());
                    adherent.setDateNaissance(adherentDetails.getDateNaissance());
                    adherent.setAdresse(adherentDetails.getAdresse());
                    adherent.setCodePostal(adherentDetails.getCodePostal());
                    adherent.setVille(adherentDetails.getVille());
                    adherent.setTelephone(adherentDetails.getTelephone());
                    adherent.setDatePaiementCotisation(adherentDetails.getDatePaiementCotisation());
                    return adherentRepository.save(adherent);
                }).orElseThrow(() -> new RuntimeException("Adhérent non trouvé avec l'ID : " + id));
    }

    @DeleteMapping("/{id}")
    public String deleteAdherent(@PathVariable Long id) {
        adherentRepository.deleteById(id);
        return "Adhérent supprimé avec succès !";
    }
}
