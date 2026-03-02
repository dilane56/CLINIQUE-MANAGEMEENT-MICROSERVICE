package com.clinique.user.service.impl;

import com.clinique.user.dto.secretaire.SecretaireDTO;
import com.clinique.user.dto.secretaire.SecretaireResponseDTO;
import com.clinique.user.enums.Roles;
import com.clinique.user.mapper.SecretaireMapper;
import com.clinique.user.model.Secretaire;
import com.clinique.user.repository.SecretaireRepository;
import com.clinique.user.repository.UtilisateurRepository;
import com.clinique.user.service.SecretaireService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class SecretaireServiceImpl implements SecretaireService {

    private final SecretaireRepository secretaireRepository;
    private final SecretaireMapper secretaireMapper;
    private final UtilisateurRepository utilisateurRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public SecretaireServiceImpl(SecretaireRepository secretaireRepository, SecretaireMapper secretaireMapper,
                                 UtilisateurRepository utilisateurRepository, BCryptPasswordEncoder passwordEncoder) {
        this.secretaireRepository = secretaireRepository;
        this.secretaireMapper = secretaireMapper;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Secretaire save(@Valid SecretaireDTO secretaireDTO) {
        if (utilisateurRepository.existsByEmail(secretaireDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        Secretaire secretaire = secretaireMapper.secretaireDtoToSecretaire(secretaireDTO);
        secretaire.setPassword(passwordEncoder.encode(secretaireDTO.getPassword()));
        secretaire.setRole(Roles.SECRETAIRE);
        secretaireRepository.save(secretaire);
        return secretaire;
    }

    @Override
    public SecretaireResponseDTO findById(Long id) {
        return secretaireMapper.secretaireToSecretaireResponseDto(secretaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaire not found")));
    }

    @Override
    public SecretaireResponseDTO update(Long id, @Valid SecretaireDTO secretaireDTO) {
        Secretaire secretaire = secretaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaire not found"));
        if (!Objects.equals(secretaire.getEmail(), secretaireDTO.getEmail()) &&
                utilisateurRepository.existsByEmail(secretaireDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        secretaire.setEmail(secretaireDTO.getEmail());
        secretaire.setPassword(passwordEncoder.encode(secretaireDTO.getPassword()));
        secretaire.setNom(secretaireDTO.getNom());
        secretaire.setPrenom(secretaireDTO.getPrenom());
        secretaire.setTelephone(secretaireDTO.getTelephone());
        secretaireRepository.save(secretaire);
        return secretaireMapper.secretaireToSecretaireResponseDto(secretaire);
    }

    @Override
    public ResponseEntity<String> deleteById(Long id) {
        Secretaire secretaire = secretaireRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretaire not found"));
        secretaireRepository.delete(secretaire);
        return ResponseEntity.ok("Secretaire deleted successfully");
    }

    @Override
    public List<SecretaireResponseDTO> findAll() {
        return secretaireMapper.secretaireListToSecretaireResponseDtoList(secretaireRepository.findAll());
    }
}
