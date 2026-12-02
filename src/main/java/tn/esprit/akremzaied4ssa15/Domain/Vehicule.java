package tn.esprit.akremzaied4ssa15.Domain;
import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import org.hibernate.type.format.jakartajson.JakartaJsonIntegration;
@FieldDefaults(level = AccessLevel.PRIVATE)

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Vehicule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVehicule;
    private String immatriculation;
    private String marque;
    private String modele;
    @Enumerated(EnumType.STRING)
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    @Enumerated(EnumType.STRING)
    StatutVehicule statut;
    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Agence agence;
    @JsonManagedReference
    @OneToMany(mappedBy = "vehicule")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    List<Maintenance> maintenances;
    @Schema(accessMode = Schema.AccessMode.READ_ONLY) // caché dans le body Swagger (POST/PUT)
    @ManyToMany
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Set<Equipement> equipements = new HashSet<>();
    @OneToMany(mappedBy = "vehicule")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    List<Reservation> reservations;
}