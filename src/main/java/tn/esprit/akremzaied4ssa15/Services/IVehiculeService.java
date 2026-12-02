package tn.esprit.akremzaied4ssa15.Services;

import tn.esprit.akremzaied4ssa15.Domain.Vehicule;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeResponseDto;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDto createVehicule(Vehicule vehicule);
    VehiculeResponseDto getVehiculeById(Long id);
    Vehicule updateVehicule(Vehicule vehicule);
    void deleteVehicule(Long id);
    List<Vehicule> getAllVehicules();
    Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence);
    Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence);
    Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement);
    Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement);
    Vehicule assignEquipementsToVehicule(Long idVehicule, List<Long> idEquipements);
    Vehicule unassignEquipementsFromVehicule(Long idVehicule, List<Long> idEquipements);
    VehiculeResponseDto toDto(Vehicule vehicule);
}