package com.clinique.user.mapper;

import com.clinique.user.dto.administrateur.AdministrateurDTO;
import com.clinique.user.dto.administrateur.AdministrateurResponseDTO;
import com.clinique.user.model.Administrateur;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AdministrateurMapper {
    private final ModelMapper modelMapper;

    public AdministrateurMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Administrateur administrateurDtoToAdministrateur(AdministrateurDTO administrateurDTO) {
        return modelMapper.map(administrateurDTO, Administrateur.class);
    }

    public AdministrateurResponseDTO administrateurToAdministrateurResponseDto(Administrateur administrateur) {
        return modelMapper.map(administrateur, AdministrateurResponseDTO.class);
    }

    public List<AdministrateurResponseDTO> administrateurListToAdministrateurResponseDtoList(List<Administrateur> administrateurs) {
        return administrateurs.stream()
                .map(this::administrateurToAdministrateurResponseDto)
                .toList();
    }
}
