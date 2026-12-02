package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Contrat;
import tn.esprit.akremzaied4ssa15.Services.IContratService;

import java.util.List;

@Tag(name = "Gestion Contrat")
@RestController
@RequestMapping("contrat")
@RequiredArgsConstructor
public class ContratRestController {

    private final IContratService contratService;

    @Operation(summary = "Ajouter un contrat")
    @PostMapping
    public Contrat add(@RequestBody Contrat contrat) {
        return contratService.add(contrat);
    }

    @Operation(summary = "Modifier un contrat")
    @PutMapping
    public Contrat update(@RequestBody Contrat contrat) {
        return contratService.update(contrat);
    }

    @Operation(summary = "Supprimer un contrat")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        contratService.delete(id);
    }

    @Operation(summary = "Recuperer un contrat par son id")
    @GetMapping("/{id}")
    public Contrat getById(@PathVariable Long id) {
        return contratService.getById(id);
    }

    @Operation(summary = "Recuperer tous les contrats")
    @GetMapping
    public List<Contrat> getAll() {
        return contratService.getAll();
    }
}
