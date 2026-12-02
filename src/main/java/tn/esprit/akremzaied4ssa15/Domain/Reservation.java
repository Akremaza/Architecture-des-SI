package tn.esprit.akremzaied4ssa15.Domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Reservation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;

    @Enumerated(EnumType.STRING)
    private StatutReservation statut;
    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Vehicule vehicule;
    @ManyToOne
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    Client client;
    @OneToOne(mappedBy = "reservation")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    Contrat contrat;
}