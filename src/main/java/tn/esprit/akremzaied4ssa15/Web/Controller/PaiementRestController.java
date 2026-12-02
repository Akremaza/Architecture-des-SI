package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Paiement;
import tn.esprit.akremzaied4ssa15.Services.IPaiementService;

import java.util.List;

@Tag(name = "Gestion Paiement")
@RestController
@RequestMapping("paiement")
@RequiredArgsConstructor
public class PaiementRestController {

    private final IPaiementService paiementService;

    @Operation(summary = "Ajouter un paiement")
    @PostMapping
    public Paiement add(@RequestBody Paiement paiement) {
        return paiementService.add(paiement);
    }

    @Operation(summary = "Modifier un paiement")
    @PutMapping
    public Paiement update(@RequestBody Paiement paiement) {
        return paiementService.update(paiement);
    }

    @Operation(summary = "Supprimer un paiement")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        paiementService.delete(id);
    }

    @Operation(summary = "Recuperer un paiement par son id")
    @GetMapping("/{id}")
    public Paiement getById(@PathVariable Long id) {
        return paiementService.getById(id);
    }

    @Operation(summary = "Recuperer tous les paiements")
    @GetMapping
    public List<Paiement> getAll() {
        return paiementService.getAll();
    }
}
