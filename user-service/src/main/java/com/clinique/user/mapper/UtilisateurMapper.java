package com.clinique.user.mapper;

import com.clinique.user.dto.auth.UserDTO;
import com.clinique.user.model.Utilisateur;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
public class UtilisateurMapper {
    private final ModelMapper modelMapper;

    public UtilisateurMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public UserDTO utilisateurToUserDTO(Utilisateur utilisateur) {
        return modelMapper.map(utilisateur, UserDTO.class);
    }
}
