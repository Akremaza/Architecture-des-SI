package tn.esprit.akremzaied4ssa15.Services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.akremzaied4ssa15.Domain.Agence;
import tn.esprit.akremzaied4ssa15.Domain.CategorieVehicule;
import tn.esprit.akremzaied4ssa15.Domain.Equipement;
import tn.esprit.akremzaied4ssa15.Domain.Vehicule;
import tn.esprit.akremzaied4ssa15.Exceptions.ResourceNotFoundException;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeMapperDto;
import tn.esprit.akremzaied4ssa15.Repositories.IAgenceRepository;
import tn.esprit.akremzaied4ssa15.Repositories.IVehiculeRepository;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeRequestDto;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeResponseDto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Slf4j
@RequiredArgsConstructor
@Service
public class VehiculeService implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementService equipementService;
    private final VehiculeMapperDto vehiculeMapperDto;

    @Override
    public VehiculeResponseDto createVehicule(VehiculeRequestDto vehiculeRequestDto) {
        Vehicule vehicule = vehiculeMapperDto.toEntity(vehiculeRequestDto); // DTO -> entité (id = null)
        return toDto(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeResponseDto getVehiculeById(Long id) {
        return toDto(findVehiculeOrThrow(id));
    }

    @Override
    public Vehicule updateVehicule(Vehicule vehicule) {
        Vehicule existant = findVehiculeOrThrow(vehicule.getIdVehicule());
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        // les relations (agence, équipements...) ne sont pas modifiées : elles sont conservées
        return vehiculeRepository.save(existant);
    }

    @Override
    public void deleteVehicule(Long id) {
        vehiculeRepository.delete(findVehiculeOrThrow(id));
    }

    @Override
    public List<Vehicule> getAllVehicules() {
        return vehiculeRepository.findAll();
    }

    @Override
    public Vehicule assignVehiculeToAgence(Long idVehicule, Long idAgence) {
        log.info("Affectation du véhicule {} à l'agence {}", idVehicule, idAgence);
        Vehicule vehicule = findVehiculeOrThrow(idVehicule);
        vehicule.setAgence(findAgenceOrThrow(idAgence));
        Vehicule saved = vehiculeRepository.save(vehicule);
        log.info("Véhicule {} affecté à l'agence {} avec succès", idVehicule, idAgence);
        return saved;
    }

    @Override
    public Vehicule addVehiculeAndAssignToAgence(Vehicule vehicule, Long idAgence) {
        log.info("Ajout d'un véhicule et affectation à l'agence {}", idAgence);
        vehicule.setIdVehicule(null); // l'id est généré automatiquement par la base
        vehicule.setAgence(findAgenceOrThrow(idAgence));
        Vehicule saved = vehiculeRepository.save(vehicule);
        log.info("Véhicule {} ajouté et affecté à l'agence {} avec succès", saved.getIdVehicule(), idAgence);
        return saved;
    }

    @Override
    @Transactional
    public Vehicule assignVehiculeToEquipement(Long idVehicule, Long idEquipement) {
        return assignEquipementsToVehicule(idVehicule, List.of(idEquipement));
    }

    @Override
    @Transactional
    public Vehicule unassignVehiculeFromEquipement(Long idVehicule, Long idEquipement) {
        return unassignEquipementsFromVehicule(idVehicule, List.of(idEquipement));
    }

    @Override
    @Transactional
    public Vehicule assignEquipementsToVehicule(Long idVehicule, List<Long> idEquipements) {
        log.info("Affectation des équipements {} au véhicule {}", idEquipements, idVehicule);
        Vehicule vehicule = findVehiculeOrThrow(idVehicule);
        vehicule.getEquipements().addAll(findEquipements(idEquipements));
        Vehicule saved = vehiculeRepository.save(vehicule);
        log.info("Équipements {} affectés au véhicule {} avec succès", idEquipements, idVehicule);
        return saved;
    }

    @Override
    @Transactional
    public Vehicule unassignEquipementsFromVehicule(Long idVehicule, List<Long> idEquipements) {
        log.info("Désaffectation des équipements {} du véhicule {}", idEquipements, idVehicule);
        Vehicule vehicule = findVehiculeOrThrow(idVehicule);
        findEquipements(idEquipements); // 404 si un des équipements n'existe pas
        vehicule.getEquipements().removeIf(e -> idEquipements.contains(e.getIdEquipement()));
        Vehicule saved = vehiculeRepository.save(vehicule);
        log.info("Équipements {} désaffectés du véhicule {} avec succès", idEquipements, idVehicule);
        return saved;
    }

    private Vehicule findVehiculeOrThrow(Long id) {
        // l'id peut être absent du body (PUT) : findById(null) lèverait une erreur 500
        return Optional.ofNullable(id).flatMap(vehiculeRepository::findById)
                .orElseThrow(() -> {
                    log.warn("Véhicule introuvable avec l'id : {}", id);
                    return new ResourceNotFoundException("Véhicule introuvable avec l'id : " + id);
                });
    }

    private Agence findAgenceOrThrow(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> {
                    log.warn("Agence introuvable avec l'id : {}", id);
                    return new ResourceNotFoundException("Agence introuvable avec l'id : " + id);
                });
    }

    private List<Equipement> findEquipements(List<Long> ids) {
        return ids.stream().map(equipementService::getEquipementById).toList();
    }

    @Override
    public VehiculeResponseDto toDto(Vehicule vehicule) {
        // la conversion est déléguée au mapper MapStruct (VehiculeMapperDtoImpl généré)
        return vehiculeMapperDto.toDto(vehicule);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorie(CategorieVehicule categorie) {
        return vehiculeRepository.findByCategorie(categorie);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndTarif(CategorieVehicule categorie, BigDecimal minTarif, BigDecimal maxTarif) {
        // Between est inclusif : minTarif <= tarifJournalier <= maxTarif
        return vehiculeRepository.findAllByCategorieAndTarifJournalierIsBetween(categorie, minTarif, maxTarif);
    }

    @Override
    public List<Vehicule> getVehiculeByCategorieAndNomAgence(CategorieVehicule categorie, String nomAgence) {
        // Agence_Nom : Spring Data fait la jointure vehicule.agence et filtre sur agence.nom
        return vehiculeRepository.findAllByCategorieAndAgence_Nom(categorie, nomAgence);
    }
}


