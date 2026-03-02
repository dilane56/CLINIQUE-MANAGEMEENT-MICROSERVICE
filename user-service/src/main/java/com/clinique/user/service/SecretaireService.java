package com.clinique.user.service;

import com.clinique.user.dto.secretaire.SecretaireDTO;
import com.clinique.user.dto.secretaire.SecretaireResponseDTO;
import com.clinique.user.model.Secretaire;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface SecretaireService {
    Secretaire save(SecretaireDTO secretaireDTO);
    SecretaireResponseDTO findById(Long id);
    SecretaireResponseDTO update(Long id, SecretaireDTO secretaireDTO);
    ResponseEntity<String> deleteById(Long id);
    List<SecretaireResponseDTO> findAll();
}
