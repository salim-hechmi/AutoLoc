
package com.example.autoloc.services;
import com.example.autoloc.entities.Vehicule;
import com.example.autoloc.repositories.VehiculeRepository;
import lombok.AllArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import com.example.autoloc.entities.Equipement;
import com.example.autoloc.repositories.EquipementRepository;
import java.util.ArrayList;
import org.springframework.transaction.annotation.Transactional;
@Service
@AllArgsConstructor
public class IVehiculeServiceImp implements IVehiculeService {
    private final VehiculeRepository vehiculeRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ajouterVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule modifierVehicule(Vehicule vehicule) {
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public List<Vehicule> consulterVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule consulterVehicule(Long idVehicule) {
        return vehiculeRepository.findById(idVehicule).orElse(null);
    }

    @Override
    public void supprimerVehicule(Long idVehicule) {
        vehiculeRepository.deleteById(idVehicule);
    }

    // Atelier JPQL : véhicules appartenant à une agence donnée
    @Override
    public List<Vehicule> getVehiculesByAgence(Long idAgence) {
        return vehiculeRepository.getVehiculesByAgence(idAgence);
    }

    // Atelier JPQL : nombre de véhicules de chaque agence
    @Override
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeRepository.countVehiculesByAgence();
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        if (equipement.getVehicules() == null) {
            equipement.setVehicules(new ArrayList<>());
        }

        equipement.getVehicules().add(vehicule);

        equipementRepository.save(equipement);

        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {

        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new RuntimeException("Vehicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new RuntimeException("Equipement introuvable"));

        if (equipement.getVehicules() != null) {

            equipement.getVehicules().removeIf(
                    v -> v.getIdVehicule().equals(idVehicule)
            );
        }
        equipementRepository.save(equipement);
        return vehicule;
    }

    // Q1: Actualisation des données des véhicules
    @Scheduled(fixedRate = 60000, initialDelay = 5000)
    public void actualiserEtatVehicules() {

        // Récupérer la liste des véhicules
        List<Vehicule> vehicules = vehiculeRepository.findAll();

        // Afficher le nombre total de véhicules
        System.out.println("Nombre total de véhicules : " + vehicules.size());

        // Afficher la date et l'heure de l'actualisation
        System.out.println("Date et heure d'actualisation : " +LocalDateTime.now());
    }
    // Q3 : Génération d'un rapport périodique
    @Scheduled(cron = "0 0 9 * * MON")
    public void genererRapportVehicules() {

        // Récupérer tous les véhicules
        List<Vehicule> vehicules = vehiculeRepository.findAll();

        // Calculer le nombre total de véhicules
        int nombreVehicules = vehicules.size();

        // Afficher le rapport
        System.out.println("===== RAPPORT DES VEHICULES =====");
        System.out.println("Nombre total de véhicules : " + nombreVehicules);
        System.out.println("Date et heure de génération : " + LocalDateTime.now());
        System.out.println("=================================");
    }
}
