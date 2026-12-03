package tn.esprit.akremzaied4ssa15.Web.Controller.Dto;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tn.esprit.akremzaied4ssa15.Domain.Vehicule;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VehiculeMapperDto {

    // source = attribut de l'entité Vehicule, target = attribut du DTO
    @Mapping(source = "idVehicule",      target = "id")
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque",          target = "marque")
    @Mapping(source = "modele",          target = "modele")
    @Mapping(source = "categorie",       target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(source = "agence.nom",      target = "nomAgence") // null si le véhicule n'a pas d'agence
    VehiculeResponseDto toDto(Vehicule vehicule);

    List<VehiculeResponseDto> toDtoList(List<Vehicule> vehicules);

    // sens inverse : VehiculeRequestDto (body du POST) -> entité Vehicule
    @Mapping(target = "idVehicule",   ignore = true) // généré par la base
    @Mapping(source = "immatriculation", target = "immatriculation")
    @Mapping(source = "marque",          target = "marque")
    @Mapping(source = "modele",          target = "modele")
    @Mapping(source = "categorie",       target = "categorie")
    @Mapping(source = "tarifJournalier", target = "tarifJournalier")
    @Mapping(target = "statut",       ignore = true)
    @Mapping(target = "agence",       ignore = true)
    @Mapping(target = "equipements",  ignore = true)
    @Mapping(target = "reservations", ignore = true)
    @Mapping(target = "maintenances", ignore = true)
    Vehicule toEntity(VehiculeRequestDto dto);
}
