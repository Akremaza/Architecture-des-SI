package tn.esprit.akremzaied4ssa15.Web.Controller.Dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import tn.esprit.akremzaied4ssa15.Domain.CategorieVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class VehiculeRequestDto {
    @NotBlank(message = "L'immatriculation ne doit pas être vide")
    @Size(min = 3, max = 7, message = "L'immatriculation doit contenir entre 3 et 7 caractères")
    String immatriculation;
    String marque;
    String modele;
    CategorieVehicule categorie;
    BigDecimal tarifJournalier;
}
