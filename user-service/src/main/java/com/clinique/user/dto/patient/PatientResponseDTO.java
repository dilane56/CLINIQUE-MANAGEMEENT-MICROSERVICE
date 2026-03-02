package com.clinique.user.dto.patient;

import com.clinique.user.enums.Sexe;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PatientResponseDTO {
    private Long id;
    private LocalDate dateNaissance;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String antecedents;
    private String allergies;
    private Sexe sexe;
    private String adresse;
}
