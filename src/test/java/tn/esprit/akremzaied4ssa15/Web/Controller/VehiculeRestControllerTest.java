package tn.esprit.akremzaied4ssa15.Web.Controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import tn.esprit.akremzaied4ssa15.Domain.CategorieVehicule;
import tn.esprit.akremzaied4ssa15.Exceptions.ResourceNotFoundException;
import tn.esprit.akremzaied4ssa15.Services.IVehiculeService;
import tn.esprit.akremzaied4ssa15.Web.Controller.Dto.VehiculeResponseDto;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

// teste uniquement la couche web : le service est simulé (pas de base de données)
@WebMvcTest(VehiculeRestController.class)
class VehiculeRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private IVehiculeService vehiculeService;

    @Test
    void getVehiculeById_retourneLeDto() throws Exception {
        CategorieVehicule categorie = CategorieVehicule.values()[0];
        VehiculeResponseDto dto = new VehiculeResponseDto();
        dto.setId(1L);
        dto.setImmatriculation("123 TU 4567");
        dto.setMarque("Peugeot");
        dto.setModele("208");
        dto.setCategorie(categorie);
        dto.setTarifJournalier(new BigDecimal("80.00"));
        dto.setNomAgence("Agence Tunis");
        when(vehiculeService.getVehiculeById(1L)).thenReturn(dto);

        mockMvc.perform(get("/vehicules/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.immatriculation").value("123 TU 4567"))
                .andExpect(jsonPath("$.marque").value("Peugeot"))
                .andExpect(jsonPath("$.modele").value("208"))
                .andExpect(jsonPath("$.categorie").value(categorie.name()))
                .andExpect(jsonPath("$.tarifJournalier").value(80.00))
                .andExpect(jsonPath("$.nomAgence").value("Agence Tunis"));
    }

    @Test
    void getVehiculeById_inexistant_retourne404() throws Exception {
        when(vehiculeService.getVehiculeById(99L))
                .thenThrow(new ResourceNotFoundException("Véhicule introuvable avec l'id : 99"));

        mockMvc.perform(get("/vehicules/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getVehiculeById_idNonNumerique_retourne400AvecMessage() throws Exception {
        mockMvc.perform(get("/vehicules/dto"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(
                        "Valeur invalide 'dto' pour le paramètre 'id' : type attendu Long"));
    }

    @Test
    void createVehicule_categorieInvalide_retourne400AvecMessage() throws Exception {
        String body = """
                {"immatriculation":"200 TU 1234","marque":"Kia","modele":"Rio",
                 "categorie":"string","tarifJournalier":90}
                """;

        mockMvc.perform(post("/vehicules/dto").contentType(MediaType.APPLICATION_JSON).content(body))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.detail").value(
                        "Valeur invalide 'string' pour le champ 'categorie'. "
                                + "Valeurs acceptées : [CITADINE, BERLINE, SUV, UTILITAIRE]"));
    }
}
