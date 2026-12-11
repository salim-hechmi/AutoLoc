
package com.example.autoloc.services;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import com.example.autoloc.mappers.ClientMapper;
import com.example.autoloc.repositories.ClientRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class IClientServiceImp implements IClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    @Override
    public ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto) {
        // 1. RequestDto -> entité (MapStruct)
        Client client = clientMapper.toEntity(clientRequestDto);

        // 2. Date d'inscription : date du jour si elle n'est pas fournie
        if (client.getDateInscription() == null) {
            client.setDateInscription(LocalDate.now());
        }

        // 3. Enregistrement puis entité -> ResponseDto
        Client clientEnregistre = clientRepository.save(client);
        return clientMapper.toResponseDto(clientEnregistre);
    }

    @Override
    public Client modifierClient(Client client) {
        return clientRepository.save(client);
    }

    @Override
    public List<ClientResponseDto> consulterClients() {
        return clientMapper.toResponseDtoList(clientRepository.findAll());
    }

    @Override
    public ClientResponseDto consulterClient(Long idClient) {
        return clientRepository.findById(idClient)
                .map(clientMapper::toResponseDto)
                .orElse(null);
    }

    @Override
    public void supprimerClient(Long idClient) {
        clientRepository.deleteById(idClient);
    }
}
