package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Vehicule;
import tn.esprit.akremzaied4ssa15.Services.IVehiculeService;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeResponseDto;

import java.util.List;

@Tag(name = "Gestion Vehicule")
@RequestMapping("/vehicules")
@RestController
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "Ajouter un vehicule")
    @PostMapping
    public VehiculeResponseDto createVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.createVehicule(vehicule);
    }

    @Operation(summary = "Recuperer un vehicule par son id")
    @GetMapping("/{id}")
    public VehiculeResponseDto getVehiculeById(@PathVariable Long id){
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Recuperer tous les vehicules")
    @GetMapping
    public List<Vehicule> getAllVehicules(){
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "Modifier un vehicule (id dans le body)")
    @PutMapping
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule){
        return vehiculeService.updateVehicule(vehicule);
    }

    @Operation(summary = "Supprimer un vehicule")
    @DeleteMapping("/{id}")
    public void deleteVehicule(@PathVariable Long id){
        vehiculeService.deleteVehicule(id);
    }

    @Operation(summary = "Affecter un vehicule a une agence")
    @PostMapping("/{idVehicule}/agence/{idAgence}")
    public Vehicule assignVehiculeToAgence(@PathVariable Long idVehicule, @PathVariable Long idAgence){
        return vehiculeService.assignVehiculeToAgence(idVehicule, idAgence);
    }

    @Operation(summary = "Ajouter un vehicule et l'affecter a une agence")
    @PostMapping("/agence/{idAgence}")
    public Vehicule addVehiculeAndAssignToAgence(@PathVariable Long idAgence, @RequestBody Vehicule vehicule){
        return vehiculeService.addVehiculeAndAssignToAgence(vehicule, idAgence);
    }

    @Operation(summary = "Affecter un equipement a un vehicule")
    @PutMapping("/{idVehicule}/{idEquipement}")
    public Vehicule assignVehiculeToEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.assignVehiculeToEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Desaffecter un equipement d'un vehicule")
    @PutMapping("/unassign/{idVehicule}/{idEquipement}")
    public Vehicule unassignVehiculeFromEquipement(@PathVariable Long idVehicule, @PathVariable Long idEquipement){
        return vehiculeService.unassignVehiculeFromEquipement(idVehicule, idEquipement);
    }

    @Operation(summary = "Affecter plusieurs equipements a un vehicule")
    @PutMapping("/{idVehicule}/equipements")
    public Vehicule assignEquipementsToVehicule(@PathVariable Long idVehicule, @RequestBody List<Long> idEquipements){
        return vehiculeService.assignEquipementsToVehicule(idVehicule, idEquipements);
    }

    @Operation(summary = "Desaffecter plusieurs equipements d'un vehicule")
    @PutMapping("/{idVehicule}/unassign-equipements")
    public Vehicule unassignEquipementsFromVehicule(@PathVariable Long idVehicule, @RequestBody List<Long> idEquipements){
        return vehiculeService.unassignEquipementsFromVehicule(idVehicule, idEquipements);
    }
}
