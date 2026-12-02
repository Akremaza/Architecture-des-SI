package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Reservation;
import tn.esprit.akremzaied4ssa15.Services.IReservationService;

import java.util.List;

@Tag(name = "Gestion Reservation")
@RestController
@RequestMapping("reservation")
@RequiredArgsConstructor
public class ReservationRestController {

    private final IReservationService reservationService;

    @Operation(summary = "Ajouter une reservation")
    @PostMapping
    public Reservation add(@RequestBody Reservation reservation) {
        return reservationService.add(reservation);
    }

    @Operation(summary = "Modifier une reservation")
    @PutMapping
    public Reservation update(@RequestBody Reservation reservation) {
        return reservationService.update(reservation);
    }

    @Operation(summary = "Supprimer une reservation")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        reservationService.delete(id);
    }

    @Operation(summary = "Recuperer une reservation par son id")
    @GetMapping("/{id}")
    public Reservation getById(@PathVariable Long id) {
        return reservationService.getById(id);
    }

    @Operation(summary = "Recuperer toutes les reservations")
    @GetMapping
    public List<Reservation> getAll() {
        return reservationService.getAll();
    }
}
