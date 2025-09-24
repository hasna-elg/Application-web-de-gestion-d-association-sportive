package com.association.rest;

import com.association.model.Groupe;
import com.association.repository.GroupeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/groupes")
public class GroupeRestController {

    @Autowired
    private GroupeRepository groupeRepository;

    @GetMapping
    public List<Groupe> getAllGroupes() {
        return groupeRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<Groupe> getGroupeById(@PathVariable Long id) {
        return groupeRepository.findById(id);
    }

    @PostMapping
    public Groupe addGroupe(@RequestBody Groupe groupe) {
        return groupeRepository.save(groupe);
    }

    @PutMapping("/{id}")
    public Groupe updateGroupe(@PathVariable Long id, @RequestBody Groupe groupeDetails) {
        return groupeRepository.findById(id)
                .map(groupe -> {
                    groupe.setNom(groupeDetails.getNom());
                    return groupeRepository.save(groupe);
                }).orElseThrow(() -> new RuntimeException("Groupe non trouvé avec l'ID : " + id));
    }

    @DeleteMapping("/{id}")
    public String deleteGroupe(@PathVariable Long id) {
        groupeRepository.deleteById(id);
        return "Groupe supprimé avec succès !";
    }
}
