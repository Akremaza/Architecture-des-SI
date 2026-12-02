package tn.esprit.akremzaied4ssa15.Domain;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@EqualsAndHashCode
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    private String nom;
    private String ville;
    private String adresse;
    private String telephone;
    @JsonBackReference
    @OneToMany(mappedBy = "agence")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    List<Vehicule> vehicules;
    @OneToMany(mappedBy = "agence")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @JsonIgnore
    List<Employe> employes;
}
