
package com.example.autoloc.repositories;

import com.example.autoloc.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    // JPQL 2 : réservations effectuées par un client donné
    @Query("SELECT r FROM Reservation r WHERE r.client.idClient = :idClient")
    List<Reservation> getReservationsByClient(@Param("idClient") Long idClient);

    // JPQL 4 : nombre de réservations de chaque client -> [idClient, nom, prenom, nombre]
    // LEFT JOIN pour garder aussi les clients qui n'ont aucune réservation (nombre = 0)
    @Query("SELECT c.idClient, c.nom, c.prenom, COUNT(r) FROM Client c LEFT JOIN c.reservations r "
            + "GROUP BY c.idClient, c.nom, c.prenom")
    List<Object[]> countReservationsByClient();
}
