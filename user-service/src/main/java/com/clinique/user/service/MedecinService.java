package com.clinique.user.service;

import com.clinique.user.dto.medecin.MedecinDTO;
import com.clinique.user.dto.medecin.MedecinResponseDTO;
import com.clinique.user.model.Medecin;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface MedecinService {
    Medecin save(MedecinDTO medecinDTO);
    MedecinResponseDTO findById(Long id);
    MedecinResponseDTO update(Long id, MedecinDTO medecinDTO);
    ResponseEntity<String> deleteById(Long id);
    List<MedecinResponseDTO> findAll();
}
