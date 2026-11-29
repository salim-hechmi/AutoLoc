package com.example.autoloc.entities;
import com.example.autoloc.entities.enums.CategorieVehicule;
import com.example.autoloc.entities.enums.StatutVehicule;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
// Masque les champs techniques du proxy Hibernate (relations LAZY)
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    @Enumerated(EnumType.STRING)
    private StatutVehicule statut;
    @ManyToOne(fetch = FetchType.LAZY)
    private Agence agence;
    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "vehicules")
    private List<Equipement> equipements;
}