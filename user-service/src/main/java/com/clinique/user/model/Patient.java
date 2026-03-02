package com.clinique.user.model;

import com.clinique.user.enums.Sexe;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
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
