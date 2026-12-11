
package com.example.autoloc.services;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto);
    Client modifierClient(Client client);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClient(Long idClient);
    void supprimerClient(Long idClient);
}
