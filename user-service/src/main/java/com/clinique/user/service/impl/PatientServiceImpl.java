package com.clinique.user.service.impl;

import com.clinique.user.dto.patient.PatientDTO;
import com.clinique.user.dto.patient.PatientResponseDTO;
import com.clinique.user.mapper.PatientMapper;
import com.clinique.user.model.Patient;
import com.clinique.user.repository.PatientRepository;
import com.clinique.user.repository.UtilisateurRepository;
import com.clinique.user.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class PatientServiceImpl implements PatientService {
    private final PatientRepository patientRepository;
    private final PatientMapper patientMapper;
    private final UtilisateurRepository utilisateurRepository;

    public PatientServiceImpl(PatientRepository patientRepository, PatientMapper patientMapper,
                              UtilisateurRepository utilisateurRepository) {
        this.patientRepository = patientRepository;
        this.patientMapper = patientMapper;
        this.utilisateurRepository = utilisateurRepository;
    }

    @Override
    public PatientResponseDTO save(@Valid PatientDTO patientDto) {
        if (utilisateurRepository.existsByEmail(patientDto.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        Patient patient = patientMapper.patientDtoToPatient(patientDto);
        patientRepository.save(patient);
        return patientMapper.patientToPatientResponseDTO(patient);
    }

    @Override
    public PatientResponseDTO findById(Long id) {
        return patientMapper.patientToPatientResponseDTO(patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found")));
    }

    @Override
    public PatientResponseDTO update(Long id, @Valid PatientDTO patientDTO) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        if (!Objects.equals(patient.getEmail(), patientDTO.getEmail()) &&
                utilisateurRepository.existsByEmail(patientDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }
        patient.setEmail(patientDTO.getEmail());
        patient.setPrenom(patientDTO.getPrenom());
        patient.setNom(patientDTO.getNom());
        patient.setSexe(patientDTO.getSexe());
        patient.setDateNaissance(patientDTO.getDateNaissance());
        patient.setAdresse(patientDTO.getAdresse());
        patient.setTelephone(patientDTO.getTelephone());
        patient.setAntecedents(patientDTO.getAntecedents());
        patient.setAllergies(patientDTO.getAllergies());
        return patientMapper.patientToPatientResponseDTO(patientRepository.save(patient));
    }

    @Override
    public ResponseEntity<String> deleteById(Long id) {
        Patient patient = patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        patientRepository.deleteById(id);
        return ResponseEntity.ok("Patient deleted successfully");
    }

    @Override
    public List<PatientResponseDTO> findAll() {
        return patientMapper.patientListToPatientResponseDtoList(patientRepository.findAll());
    }
}
