package com.clinique.user.model;

import com.clinique.user.enums.Roles;
import com.clinique.user.enums.UserStatus;
import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDate;

@Data
@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Utilisateur {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;
    private String nom;
    private String prenom;
    @Column(nullable = false)
    private String password;
    private String telephone;
    @Enumerated(EnumType.STRING)
    private UserStatus status;

    private Instant derniereConnexion;
    @Column(nullable = false)
    private Roles role;
    private LocalDate dateCreation;
    private String adresse;

    public Utilisateur() {
    }
}
