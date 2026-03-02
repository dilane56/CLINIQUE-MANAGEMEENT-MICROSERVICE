package com.clinique.user.dto.medecin;

import com.clinique.user.dto.utilisateur.UtilisateurResponseDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MedecinResponseDTO extends UtilisateurResponseDTO {
    private String specialite;
}
