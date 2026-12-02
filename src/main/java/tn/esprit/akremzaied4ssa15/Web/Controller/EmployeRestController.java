package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Employe;
import tn.esprit.akremzaied4ssa15.Services.IEmployeService;

import java.util.List;

@Tag(name = "Gestion Employe")
@RestController
@RequestMapping("employe")
@RequiredArgsConstructor
public class EmployeRestController {

    private final IEmployeService employeService;

    @Operation(summary = "Ajouter un employe")
    @PostMapping
    public Employe add(@RequestBody Employe employe) {
        return employeService.add(employe);
    }

    @Operation(summary = "Modifier un employe")
    @PutMapping
    public Employe update(@RequestBody Employe employe) {
        return employeService.update(employe);
    }

    @Operation(summary = "Supprimer un employe")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeService.delete(id);
    }

    @Operation(summary = "Recuperer un employe par son id")
    @GetMapping("/{id}")
    public Employe getById(@PathVariable Long id) {
        return employeService.getById(id);
    }

    @Operation(summary = "Recuperer tous les employes")
    @GetMapping
    public List<Employe> getAll() {
        return employeService.getAll();
    }
}
