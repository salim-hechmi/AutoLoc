package com.example.autoloc.controllers;
import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import com.example.autoloc.services.IClientService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {
    private final IClientService clientService;

    // Ajout : reçoit un ClientRequestDto, renvoie un ClientResponseDto
    @PostMapping
    public ClientResponseDto ajouterClient(@RequestBody ClientRequestDto clientRequestDto) {
        return clientService.ajouterClient(clientRequestDto);
    }
    @PutMapping
    public Client modifierClient(@RequestBody Client client) {
        return clientService.modifierClient(client);
    }
    @GetMapping
    public List<ClientResponseDto> getall() {
        return clientService.consulterClients();
    }
    // Consultation par identifiant : renvoie un ClientResponseDto
    @GetMapping("/getById/{idClient}")
    public ClientResponseDto getClientById(@PathVariable Long idClient) {
        return clientService.consulterClient(idClient);
    }
    @DeleteMapping("/delete/{idClient}")
    public void deleteClient(@PathVariable Long idClient) {
        clientService.supprimerClient(idClient);
    }
}
