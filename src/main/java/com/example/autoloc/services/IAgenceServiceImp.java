package com.example.autoloc.services;
import com.example.autoloc.entities.Agence;
import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.repositories.AgenceRepository;
import com.example.autoloc.repositories.VehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
@Service
@AllArgsConstructor
public class IAgenceServiceImp implements IAgenceService {

    private final AgenceRepository agenceRepository;
    private final VehiculeRepository vehiculeRepository;

    @Override
    public Agence ajouterAgence(Agence agence) {
        return agenceRepository.save(agence);
    }
    @Override
    public Agence modifierAgence(Agence agence) {
        return agenceRepository.save(agence);
    }
    @Override
    public List<Agence> consulterAgences() {
        return agenceRepository.findAll();
    }
    @Override
    public Agence consulterAgence(Long idAgence) {
        return agenceRepository.findById(idAgence).orElse(null);
    }

    @Override
    public void supprimerAgence(Long idAgence) {
        agenceRepository.deleteById(idAgence);
    }

    @Override
    @Transactional
    public Agence ajouterAgenceEtAffecterVehicules(Agence agence) {

        // 1. Enregistrer l'agence
        Agence nouvelleAgence = agenceRepository.save(agence);

        // 2. Récupérer la liste des véhicules
        List<Vehicule> vehicules = agence.getVehicules();

        // 3. Affecter chaque véhicule à l'agence
        if (vehicules != null) {
            for (Vehicule vehicule : vehicules) {

                vehicule.setAgence(nouvelleAgence);

                // 4. Enregistrer le véhicule
                vehiculeRepository.save(vehicule);
            }
        }

        return nouvelleAgence;
    }
    // Q2 : Suivi du nombre d'agences
    @Scheduled(fixedDelay = 120000)
    public void suivreNombreAgences() {

        // Récupérer la liste des agences
        List<Agence> agences = agenceRepository.findAll();

        // Afficher le nombre total d'agences
        System.out.println("Nombre total d'agences : " + agences.size());

        // Afficher la date et l'heure de vérification
        System.out.println("Date et heure de vérification : " + LocalDateTime.now());
    }
}
