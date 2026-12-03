package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.CategorieVehicule;
import tn.esprit.akremzaied4ssa15.Domain.Vehicule;
import tn.esprit.akremzaied4ssa15.Services.IVehiculeService;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeRequestDto;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.List;

@Tag(name = "Gestion Vehicule")
@RequestMapping("/vehicules")
@RestController
@RequiredArgsConstructor
public class VehiculeRestController {

    private final IVehiculeService vehiculeService;

    @Operation(summary = "[DTO] Ajouter un vehicule (retourne VehiculeResponseDto)")
    @PostMapping("/dto")
    public VehiculeResponseDto createVehicule(@Valid @RequestBody VehiculeRequestDto vehiculeRequestDto){
        return vehiculeService.createVehicule(vehiculeRequestDto);
    }

    @Operation(summary = "Recuperer un vehicule par son id")
    @GetMapping("/{id}")
    public VehiculeResponseDto getVehiculeById(@PathVariable Long id){
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Recuperer un vehicule DTO par son id")
    @GetMapping("/dto/{id}")
    public VehiculeResponseDto getVehiculeDtoById(@PathVariable Long id){
        return vehiculeService.getVehiculeById(id);
    }

    @Operation(summary = "Recuperer tous les vehicules")
    @GetMapping
    public List<Vehicule> getAllVehicules(){
        return vehiculeService.getAllVehicules();
    }

    @Operation(summary = "Recuperer les vehicules d'une categorie")
    @GetMapping("/categorie/{categorie}")
    public List<Vehicule> getVehiculeByCategorie(@PathVariable CategorieVehicule categorie){
        return vehiculeService.getVehiculeByCategorie(categorie);
    }

    @Operation(summary = "Recuperer les vehicules d'une categorie dont le tarif est entre min et max")
    @GetMapping("/categorie/{categorie}/tarif")
    public List<Vehicule> getVehiculeByCategorieAndTarif(@PathVariable CategorieVehicule categorie,
                                                         @RequestParam BigDecimal minTarif,
                                                         @RequestParam BigDecimal maxTarif){
        return vehiculeService.getVehiculeByCategorieAndTarif(categorie, minTarif, maxTarif);
    }

    @Operation(summary = "Recuperer les vehicules d'une categorie dans une agence (par nom d'agence)")
    @GetMapping("/categorie/{categorie}/agence")
    public List<Vehicule> getVehiculeByCategorieAndNomAgence(@PathVariable CategorieVehicule categorie,
                                                             @RequestParam String nomAgence){
        return vehiculeService.getVehiculeByCategorieAndNomAgence(categorie, nomAgence);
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
