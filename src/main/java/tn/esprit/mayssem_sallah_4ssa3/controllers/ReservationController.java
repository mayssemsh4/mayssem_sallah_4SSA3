package tn.esprit.mayssem_sallah_4ssa3.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.mayssem_sallah_4ssa3.entité.Reservation;
import tn.esprit.mayssem_sallah_4ssa3.services.interfaces.IReservationService;

import java.time.LocalDate;
import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/reservation")
public class ReservationController {

    IReservationService reservationService;

    @PostMapping("/ajouter")
    public Reservation ajouterReservation(@RequestBody Reservation r) { return reservationService.ajouterReservation(r); }

    @PutMapping("/modifier")
    public Reservation updateReservation(@RequestBody Reservation r) { return reservationService.updateReservation(r); }

    @DeleteMapping("/supprimer/{id}")
    public void deleteReservation(@PathVariable Long id) { reservationService.deleteReservation(id); }

    @GetMapping("/get/{id}")
    public Reservation getReservation(@PathVariable Long id) { return reservationService.getReservation(id); }

    @GetMapping("/getAll")
    public List<Reservation> getAllReservations() { return reservationService.getAllReservations(); }

    @GetMapping("/debutApres/{date}")
    public List<Reservation> getDebutApres(@PathVariable LocalDate date) {
        return reservationService.getReservationsDebutApres(date);
    }

    @GetMapping("/finAvant/{date}")
    public List<Reservation> getFinAvant(@PathVariable LocalDate date) {
        return reservationService.getReservationsFinAvant(date);
    }
}
