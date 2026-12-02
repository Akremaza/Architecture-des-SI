package tn.esprit.akremzaied4ssa15.Config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.akremzaied4ssa15.Domain.*;
import tn.esprit.akremzaied4ssa15.Repositories.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;

/**
 * Remplit la base automatiquement au démarrage de l'application (à la place de data.sql).
 * Les id sont générés par la base : on relie les objets entre eux en Java (setAgence, setVehicule...).
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final IAgenceRepository agenceRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IEquipementRepository equipementRepository;
    private final IEmployeRepository employeRepository;
    private final IClientRepository clientRepository;
    private final IMaintenanceRepository maintenanceRepository;
    private final IReservationRepository reservationRepository;
    private final IContratRepository contratRepository;
    private final IPaiementRepository paiementRepository;

    @Override
    @Transactional
    public void run(String... args) {
        // Si la base contient déjà des données, on ne fait rien (évite les doublons)
        if (agenceRepository.count() > 0) {
            log.info("Base déjà remplie, DataInitializer ignoré.");
            return;
        }

        // ---------- Agences ----------
        Agence tunis = agence("AutoLoc Tunis Centre", "Tunis", "12 Avenue Habib Bourguiba", "71000001");
        Agence sousse = agence("AutoLoc Sousse", "Sousse", "45 Boulevard du 14 Janvier", "73000002");
        Agence sfax = agence("AutoLoc Sfax", "Sfax", "8 Route de Tunis", "74000003");
        agenceRepository.saveAll(List.of(tunis, sousse, sfax));

        // ---------- Équipements ----------
        Equipement gps = equipement("GPS");
        Equipement siegeBebe = equipement("Siège bébé");
        Equipement clim = equipement("Climatisation");
        Equipement galerie = equipement("Galerie de toit");
        equipementRepository.saveAll(List.of(gps, siegeBebe, clim, galerie));

        // ---------- Véhicules (chacun affecté à une agence + des équipements) ----------
        Vehicule clio = vehicule("210 TU 1234", "Renault", "Clio", CategorieVehicule.CITADINE, "80", StatutVehicule.DISPONIBLE, tunis, List.of(clim));
        Vehicule p508 = vehicule("215 TU 5678", "Peugeot", "508", CategorieVehicule.BERLINE, "150", StatutVehicule.LOUE, tunis, List.of(gps, clim));
        Vehicule sportage = vehicule("220 TU 9012", "Kia", "Sportage", CategorieVehicule.SUV, "200", StatutVehicule.DISPONIBLE, tunis, List.of(gps, siegeBebe, clim));
        Vehicule polo = vehicule("212 TU 3456", "Volkswagen", "Polo", CategorieVehicule.CITADINE, "85", StatutVehicule.DISPONIBLE, sousse, List.of(clim));
        Vehicule tucson = vehicule("218 TU 7890", "Hyundai", "Tucson", CategorieVehicule.SUV, "190", StatutVehicule.MAINTENANCE, sousse, List.of(gps, clim));
        Vehicule doblo = vehicule("223 TU 2345", "Fiat", "Doblo", CategorieVehicule.UTILITAIRE, "120", StatutVehicule.DISPONIBLE, sfax, List.of(galerie));
        Vehicule corolla = vehicule("225 TU 6789", "Toyota", "Corolla", CategorieVehicule.BERLINE, "140", StatutVehicule.LOUE, sfax, List.of(gps, clim));
        vehiculeRepository.saveAll(List.of(clio, p508, sportage, polo, tucson, doblo, corolla));

        // ---------- Employés ----------
        employeRepository.saveAll(List.of(
                employe("Ben Ali", "Sami", RoleEmploye.MANAGER, tunis),
                employe("Trabelsi", "Ines", RoleEmploye.AGENT, tunis),
                employe("Gharbi", "Youssef", RoleEmploye.MANAGER, sousse),
                employe("Mansour", "Amel", RoleEmploye.AGENT, sfax)
        ));

        // ---------- Clients ----------
        Client ahmed = client("Haddad", "Ahmed", "ahmed.haddad@mail.tn", "22111222", "P-123456", LocalDate.of(2025, 3, 10));
        Client salma = client("Jaziri", "Salma", "salma.jaziri@mail.tn", "55333444", "P-654321", LocalDate.of(2025, 9, 1));
        Client karim = client("Bouzid", "Karim", "karim.bouzid@mail.tn", "98555666", "P-112233", LocalDate.of(2026, 1, 20));
        clientRepository.saveAll(List.of(ahmed, salma, karim));

        // ---------- Maintenance (le Tucson est en maintenance) ----------
        Maintenance m = new Maintenance();
        m.setDateDebut(LocalDate.of(2026, 11, 15));
        m.setDateFin(LocalDate.of(2026, 11, 22));
        m.setDescription("Vidange et changement des plaquettes de frein");
        m.setVehicule(tucson);
        maintenanceRepository.save(m);

        // ---------- Réservations ----------
        Reservation r1 = reservation(LocalDate.of(2026, 11, 16), LocalDate.of(2026, 11, 20), StatutReservation.CONFIRMEE, p508, ahmed);
        Reservation r2 = reservation(LocalDate.of(2026, 11, 17), LocalDate.of(2026, 11, 24), StatutReservation.CONFIRMEE, corolla, salma);
        Reservation r3 = reservation(LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 5), StatutReservation.EN_ATTENTE, sportage, karim);
        reservationRepository.saveAll(List.of(r1, r2, r3));

        // ---------- Contrats + paiements (cascade : les paiements sont sauvegardés avec le contrat) ----------
        contratRepository.save(contrat(r1, LocalDate.of(2026, 11, 16), "600",
                paiement("300", LocalDate.of(2026, 11, 16), ModePaiement.CARTE),
                paiement("300", LocalDate.of(2026, 11, 20), ModePaiement.ESPECES)));
        contratRepository.save(contrat(r2, LocalDate.of(2026, 11, 17), "980",
                paiement("980", LocalDate.of(2026, 11, 17), ModePaiement.VIREMENT)));

        log.info("Base remplie : {} agences, {} véhicules, {} clients, {} réservations, {} paiements.",
                agenceRepository.count(), vehiculeRepository.count(), clientRepository.count(),
                reservationRepository.count(), paiementRepository.count());
    }

    // ================= Méthodes utilitaires pour créer les objets =================

    private Agence agence(String nom, String ville, String adresse, String telephone) {
        Agence a = new Agence();
        a.setNom(nom);
        a.setVille(ville);
        a.setAdresse(adresse);
        a.setTelephone(telephone);
        return a;
    }

    private Equipement equipement(String libelle) {
        Equipement e = new Equipement();
        e.setLibelle(libelle);
        return e;
    }

    private Vehicule vehicule(String immat, String marque, String modele, CategorieVehicule categorie,
                              String tarif, StatutVehicule statut, Agence agence, List<Equipement> equipements) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(immat);
        v.setMarque(marque);
        v.setModele(modele);
        v.setCategorie(categorie);
        v.setTarifJournalier(new BigDecimal(tarif));
        v.setStatut(statut);
        v.setAgence(agence);
        v.setEquipements(new HashSet<>(equipements));
        return v;
    }

    private Employe employe(String nom, String prenom, RoleEmploye role, Agence agence) {
        Employe e = new Employe();
        e.setNom(nom);
        e.setPrenom(prenom);
        e.setRole(role);
        e.setAgence(agence);
        return e;
    }

    private Client client(String nom, String prenom, String email, String tel, String permis, LocalDate inscription) {
        Client c = new Client();
        c.setNom(nom);
        c.setPrenom(prenom);
        c.setEmail(email);
        c.setTelephone(tel);
        c.setNumPermis(permis);
        c.setDateInscription(inscription);
        return c;
    }

    private Reservation reservation(LocalDate debut, LocalDate fin, StatutReservation statut, Vehicule v, Client c) {
        Reservation r = new Reservation();
        r.setDateDebut(debut);
        r.setDateFin(fin);
        r.setStatut(statut);
        r.setVehicule(v);
        r.setClient(c);
        return r;
    }

    private Paiement paiement(String montant, LocalDate date, ModePaiement mode) {
        Paiement p = new Paiement();
        p.setMontant(new BigDecimal(montant));
        p.setDatePaiement(date);
        p.setModePaiement(mode);
        return p;
    }

    private Contrat contrat(Reservation r, LocalDate signature, String total, Paiement... paiements) {
        Contrat c = new Contrat();
        c.setReservation(r);
        c.setDateSignature(signature);
        c.setMontantTotal(new BigDecimal(total));
        c.setValide(true);
        List<Paiement> list = new java.util.ArrayList<>(List.of(paiements));
        list.forEach(p -> p.setContrat(c)); // chaque paiement pointe vers son contrat
        c.setPaiements(list);
        return c;
    }
}
