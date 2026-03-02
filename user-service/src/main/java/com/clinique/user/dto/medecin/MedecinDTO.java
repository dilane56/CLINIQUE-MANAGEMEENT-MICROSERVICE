package com.clinique.user.dto.medecin;

import com.clinique.user.dto.utilisateur.UtilisateurDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class MedecinDTO extends UtilisateurDTO {
    private String specialite;
}
