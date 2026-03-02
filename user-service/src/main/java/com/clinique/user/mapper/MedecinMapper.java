package com.clinique.user.mapper;

import com.clinique.user.dto.medecin.MedecinDTO;
import com.clinique.user.dto.medecin.MedecinResponseDTO;
import com.clinique.user.model.Medecin;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MedecinMapper {
    private final ModelMapper modelMapper;

    public MedecinMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Medecin medecinDtoToMedecin(MedecinDTO medecinDTO) {
        return modelMapper.map(medecinDTO, Medecin.class);
    }

    public MedecinResponseDTO medecinToMedecinResponseDto(Medecin medecin) {
        return modelMapper.map(medecin, MedecinResponseDTO.class);
    }

    public List<MedecinResponseDTO> medecinListToMedecinResponseDtoList(List<Medecin> medecins) {
        return medecins.stream()
                .map(this::medecinToMedecinResponseDto)
                .toList();
    }
}
