package tn.esprit.akremzaied4ssa15.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.akremzaied4ssa15.Domain.CategorieVehicule;
import tn.esprit.akremzaied4ssa15.Domain.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findAllByCategorieAndTarifJournalierIsBetween(CategorieVehicule categorie, BigDecimal minTarif, BigDecimal maxTarif);
    List<Vehicule> findAllByCategorieAndAgence_Nom(CategorieVehicule categorie, String nomAgence);
}