package com.clinique.user.repository;

import com.clinique.user.model.Secretaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SecretaireRepository extends JpaRepository<Secretaire, Long> {
    Secretaire findByEmail(String email);
}
