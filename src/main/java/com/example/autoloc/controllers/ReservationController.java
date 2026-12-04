package com.example.autoloc.controllers;
import com.example.autoloc.entities.Reservation;
import com.example.autoloc.services.IReservationService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/reservation")
public class ReservationController {
    private final IReservationService reservationService;
    @PostMapping
    public Reservation ajouterReservation(
            @RequestBody Reservation reservation) {
        return reservationService.ajouterReservation(reservation);
    }
    @PutMapping
    public Reservation modifierReservation(
            @RequestBody Reservation reservation) {
        return reservationService.modifierReservation(reservation);
    }
    @GetMapping
    public List<Reservation> getall() {
        return reservationService.consulterReservations();
    }
    @GetMapping("/getById/{idReservation}")
    public Reservation getReservationById(
            @PathVariable Long idReservation) {
        return reservationService.consulterReservation(idReservation);
    }
    @DeleteMapping("/delete/{idReservation}")
    public void deleteReservation(@PathVariable Long idReservation) {
        reservationService.supprimerReservation(idReservation);
    }

    // Atelier JPQL : réservations effectuées par un client
    @GetMapping("/getReservationsByClient/{idClient}")
    public List<Reservation> getReservationsByClient(@PathVariable Long idClient) {
        return reservationService.getReservationsByClient(idClient);
    }

    // Atelier JPQL : nombre de réservations de chaque client -> [idClient, nom, prenom, nombre]
    @GetMapping("/countReservationsByClient")
    public List<Object[]> countReservationsByClient() {
        return reservationService.countReservationsByClient();
    }
}
