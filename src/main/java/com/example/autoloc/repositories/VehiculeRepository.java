
package com.example.autoloc.repositories;

import com.example.autoloc.entities.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // JPQL 1 : véhicules appartenant à une agence donnée
    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    // JPQL 3 : nombre de véhicules de chaque agence -> [idAgence, nom, nombre]
    // LEFT JOIN pour garder aussi les agences qui n'ont aucun véhicule (nombre = 0)
    @Query("SELECT a.idAgence, a.nom, COUNT(v) FROM Agence a LEFT JOIN a.vehicules v "
            + "GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}
