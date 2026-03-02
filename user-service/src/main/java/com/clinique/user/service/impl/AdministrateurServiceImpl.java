package com.clinique.user.service.impl;

import com.clinique.user.dto.administrateur.AdministrateurDTO;
import com.clinique.user.dto.administrateur.AdministrateurResponseDTO;
import com.clinique.user.enums.Roles;
import com.clinique.user.mapper.AdministrateurMapper;
import com.clinique.user.model.Administrateur;
import com.clinique.user.repository.AdministrateurRepository;
import com.clinique.user.repository.UtilisateurRepository;
import com.clinique.user.service.AdministrateurService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class AdministrateurServiceImpl implements AdministrateurService {

    private final AdministrateurRepository administrateurRepository;
    private final AdministrateurMapper administrateurMapper;
    private final UtilisateurRepository utilisateurRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public AdministrateurServiceImpl(AdministrateurRepository administrateurRepository,
                                     AdministrateurMapper administrateurMapper,
                                     UtilisateurRepository utilisateurRepository,
                                     BCryptPasswordEncoder passwordEncoder) {
        this.administrateurRepository = administrateurRepository;
        this.administrateurMapper = administrateurMapper;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Administrateur save(@Valid AdministrateurDTO administrateurDTO) {
        if (utilisateurRepository.existsByEmail(administrateurDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        Administrateur administrateur = administrateurMapper.administrateurDtoToAdministrateur(administrateurDTO);
        administrateur.setPassword(passwordEncoder.encode(administrateurDTO.getPassword()));
        administrateur.setRole(Roles.ADMIN);
        administrateurRepository.save(administrateur);
        return administrateur;
    }

    @Override
    public AdministrateurResponseDTO findById(Long id) {
        return administrateurMapper.administrateurToAdministrateurResponseDto(
                administrateurRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Administrateur not found")));
    }

    @Override
    public AdministrateurResponseDTO update(Long id, @Valid AdministrateurDTO administrateurDTO) {
        Administrateur administrateur = administrateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrateur not found"));
        if (!Objects.equals(administrateur.getEmail(), administrateurDTO.getEmail()) &&
                utilisateurRepository.existsByEmail(administrateurDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        administrateur.setEmail(administrateurDTO.getEmail());
        administrateur.setPassword(passwordEncoder.encode(administrateurDTO.getPassword()));
        administrateur.setNom(administrateurDTO.getNom());
        administrateur.setPrenom(administrateurDTO.getPrenom());
        administrateur.setTelephone(administrateurDTO.getTelephone());
        administrateurRepository.save(administrateur);
        return administrateurMapper.administrateurToAdministrateurResponseDto(administrateur);
    }

    @Override
    public ResponseEntity<String> deleteById(Long id) {
        Administrateur administrateur = administrateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Administrateur not found"));
        administrateurRepository.delete(administrateur);
        return ResponseEntity.ok("Administrateur deleted successfully");
    }

    @Override
    public List<AdministrateurResponseDTO> findAll() {
        return administrateurMapper.administrateurListToAdministrateurResponseDtoList(
                administrateurRepository.findAll());
    }
}
