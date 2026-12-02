package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Agence;
import tn.esprit.akremzaied4ssa15.Services.IAgenceService;

import java.util.List;

@Tag(name = "Gestion Agence")
@RestController
@RequestMapping("agence")
@RequiredArgsConstructor
public class AgenceRestController {

    private final IAgenceService agenceService;

    @Operation(summary = "Ajouter une agence")
    @PostMapping
    public Agence add(@RequestBody Agence agence) {
        return agenceService.add(agence);
    }

    @Operation(summary = "Modifier une agence")
    @PutMapping
    public Agence update(@RequestBody Agence agence) {
        return agenceService.update(agence);
    }

    @Operation(summary = "Supprimer une agence")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        agenceService.delete(id);
    }

    @Operation(summary = "Recuperer une agence par son id")
    @GetMapping("/{id}")
    public Agence getById(@PathVariable Long id) {
        return agenceService.getById(id);
    }

    @Operation(summary = "Recuperer toutes les agences")
    @GetMapping
    public List<Agence> getAll() {
        return agenceService.getAll();
    }
}
