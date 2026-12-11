package com.example.autoloc.mappers;

import com.example.autoloc.dto.ClientRequestDto;
import com.example.autoloc.dto.ClientResponseDto;
import com.example.autoloc.entities.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

// MapStruct génère l'implémentation à la compilation (ClientMapperImpl),
// enregistrée comme bean Spring grâce à componentModel = "spring".
@Mapper(componentModel = "spring")
public interface ClientMapper {

    // RequestDto -> entité : l'id est généré par la base,
    // les réservations ne viennent pas du formulaire d'ajout
    @Mapping(target = "idClient", ignore = true)
    @Mapping(target = "reservations", ignore = true)
    Client toEntity(ClientRequestDto clientRequestDto);

    // Entité -> ResponseDto
    ClientResponseDto toResponseDto(Client client);

    // Liste d'entités -> liste de ResponseDto
    List<ClientResponseDto> toResponseDtoList(List<Client> clients);
}
