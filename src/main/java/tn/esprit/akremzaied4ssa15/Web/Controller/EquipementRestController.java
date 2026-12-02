package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Equipement;
import tn.esprit.akremzaied4ssa15.Services.IEquipementService;

import java.util.List;

@Tag(name = "Gestion Equipement")
@RestController
@RequestMapping("equipement")
@RequiredArgsConstructor
public class EquipementRestController {

    private final IEquipementService equipementService;

    @Operation(summary = "Ajouter un equipement")
    @PostMapping
    public Equipement add(@RequestBody Equipement equipement) {
        return equipementService.add(equipement);
    }

    @Operation(summary = "Modifier un equipement")
    @PutMapping
    public Equipement update(@RequestBody Equipement equipement) {
        return equipementService.update(equipement);
    }

    @Operation(summary = "Supprimer un equipement")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        equipementService.delete(id);
    }

    @Operation(summary = "Recuperer un equipement par son id")
    @GetMapping("/{id}")
    public Equipement getById(@PathVariable Long id) {
        return equipementService.getEquipementById(id);
    }

    @Operation(summary = "Recuperer tous les equipements")
    @GetMapping
    public List<Equipement> getAll() {
        return equipementService.getAll();
    }
}
