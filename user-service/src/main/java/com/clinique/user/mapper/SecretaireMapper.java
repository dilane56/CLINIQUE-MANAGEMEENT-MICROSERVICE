package com.clinique.user.mapper;

import com.clinique.user.dto.secretaire.SecretaireDTO;
import com.clinique.user.dto.secretaire.SecretaireResponseDTO;
import com.clinique.user.model.Secretaire;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SecretaireMapper {
    private final ModelMapper modelMapper;

    public SecretaireMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Secretaire secretaireDtoToSecretaire(SecretaireDTO secretaireDTO) {
        return modelMapper.map(secretaireDTO, Secretaire.class);
    }

    public SecretaireResponseDTO secretaireToSecretaireResponseDto(Secretaire secretaire) {
        return modelMapper.map(secretaire, SecretaireResponseDTO.class);
    }

    public List<SecretaireResponseDTO> secretaireListToSecretaireResponseDtoList(List<Secretaire> secretaires) {
        return secretaires.stream()
                .map(this::secretaireToSecretaireResponseDto)
                .toList();
    }
}
