package com.example.autoloc.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

// Données envoyées par l'utilisateur pour créer un client :
// pas d'identifiant (généré par la base) ni de liste de réservations.
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDto {
    private String nom;
    private String prenom;
    private String email;              // facultatif
    private String telephone;          // facultatif
    private String numPermis;
    private LocalDate dateInscription; // facultative : date du jour si elle est absente
}
