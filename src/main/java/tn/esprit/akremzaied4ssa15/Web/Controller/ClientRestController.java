package tn.esprit.akremzaied4ssa15.Web.Controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.akremzaied4ssa15.Domain.Client;
import tn.esprit.akremzaied4ssa15.Services.IClientService;

import java.util.List;

@Tag(name = "Gestion Client")
@RestController
@RequestMapping("client")
@RequiredArgsConstructor
public class ClientRestController {

    private final IClientService clientService;

    @Operation(summary = "Ajouter un client")
    @PostMapping
    public Client add(@RequestBody Client client) {
        return clientService.add(client);
    }

    @Operation(summary = "Modifier un client")
    @PutMapping
    public Client update(@RequestBody Client client) {
        return clientService.update(client);
    }

    @Operation(summary = "Supprimer un client")
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        clientService.delete(id);
    }

    @Operation(summary = "Recuperer un client par son id")
    @GetMapping("/{id}")
    public Client getById(@PathVariable Long id) {
        return clientService.getById(id);
    }

    @Operation(summary = "Recuperer tous les clients")
    @GetMapping
    public List<Client> getAll() {
        return clientService.getAll();
    }
}
