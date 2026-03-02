package com.clinique.user.dto.utilisateur;

import com.clinique.user.enums.Roles;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class UtilisateurDTO {

    @NotNull(message = "Password is required")
    @NotBlank(message = "Password cannot be blank")
    private String password;
    @NotNull(message = "Email is required")
    @NotBlank(message = "Email cannot be blank")
    private String email;
    private String nom;
    private String prenom;
    private String telephone;
    private Roles role;
}
