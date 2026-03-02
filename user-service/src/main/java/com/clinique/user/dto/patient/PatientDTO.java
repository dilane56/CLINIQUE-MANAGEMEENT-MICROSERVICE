package com.clinique.user.dto.patient;

import com.clinique.user.enums.Sexe;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientDTO {

    @NotNull(message = "Email is required")
    @NotBlank(message = "Email cannot be blank")
    private String email;
    private String nom;
    private String prenom;
    private String telephone;
    private LocalDate dateNaissance;
    private String antecedents;
    private String allergies;
    private Sexe sexe;
    private String adresse;
}
