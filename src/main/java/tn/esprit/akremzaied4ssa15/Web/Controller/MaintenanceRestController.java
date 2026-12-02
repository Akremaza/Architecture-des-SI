package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Maintenance;
import tn.esprit.akremzaied4ssa15.Services.IMaintenanceService;

import java.util.List;

@Tag(name = "Gestion Maintenance")
@RestController
@RequestMapping("maintenance")
@RequiredArgsConstructor
public class MaintenanceRestController {

    private final IMaintenanceService maintenanceService;

    @Operation(summary = "Ajouter une maintenance")
    @PostMapping
    public Maintenance add(@RequestBody Maintenance maintenance) {
        return maintenanceService.add(maintenance);
    }

    @Operation(summary = "Modifier une maintenance")
    @PutMapping
    public Maintenance update(@RequestBody Maintenance maintenance) {
        return maintenanceService.update(maintenance);
    }

    @Operation(summary = "Supprimer une maintenance")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        maintenanceService.delete(id);
    }

    @Operation(summary = "Recuperer une maintenance par son id")
    @GetMapping("/{id}")
    public Maintenance getById(@PathVariable Long id) {
        return maintenanceService.getById(id);
    }

    @Operation(summary = "Recuperer toutes les maintenances")
    @GetMapping
    public List<Maintenance> getAll() {
        return maintenanceService.getAll();
    }
}
