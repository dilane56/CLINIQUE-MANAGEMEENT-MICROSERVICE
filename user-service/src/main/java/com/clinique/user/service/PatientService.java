package com.clinique.user.service;

import com.clinique.user.dto.patient.PatientDTO;
import com.clinique.user.dto.patient.PatientResponseDTO;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PatientService {
    PatientResponseDTO save(PatientDTO patientDto);
    PatientResponseDTO findById(Long id);
    PatientResponseDTO update(Long id, PatientDTO patientDTO);
    ResponseEntity<String> deleteById(Long id);
    List<PatientResponseDTO> findAll();
}
