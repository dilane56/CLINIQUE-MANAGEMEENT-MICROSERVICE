package com.clinique.user.service;

import com.clinique.user.dto.administrateur.AdministrateurDTO;
import com.clinique.user.dto.administrateur.AdministrateurResponseDTO;
import com.clinique.user.model.Administrateur;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface AdministrateurService {
    Administrateur save(AdministrateurDTO administrateurDTO);
    AdministrateurResponseDTO findById(Long id);
    AdministrateurResponseDTO update(Long id, AdministrateurDTO administrateurDTO);
    ResponseEntity<String> deleteById(Long id);
    List<AdministrateurResponseDTO> findAll();
}
