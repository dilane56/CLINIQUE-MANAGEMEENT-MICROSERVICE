package com.clinique.user.service.impl;

import com.clinique.user.dto.medecin.MedecinDTO;
import com.clinique.user.dto.medecin.MedecinResponseDTO;
import com.clinique.user.enums.Roles;
import com.clinique.user.mapper.MedecinMapper;
import com.clinique.user.model.Medecin;
import com.clinique.user.repository.MedecinRepository;
import com.clinique.user.repository.UtilisateurRepository;
import com.clinique.user.service.MedecinService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@Transactional
public class MedecinServiceImpl implements MedecinService {

    private final MedecinRepository medecinRepository;
    private final MedecinMapper medecinMapper;
    private final UtilisateurRepository utilisateurRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public MedecinServiceImpl(MedecinRepository medecinRepository, MedecinMapper medecinMapper,
                              UtilisateurRepository utilisateurRepository, BCryptPasswordEncoder passwordEncoder) {
        this.medecinRepository = medecinRepository;
        this.medecinMapper = medecinMapper;
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public Medecin save(@Valid MedecinDTO medecinDTO) {
        if (utilisateurRepository.existsByEmail(medecinDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        Medecin medecin = medecinMapper.medecinDtoToMedecin(medecinDTO);
        medecin.setPassword(passwordEncoder.encode(medecinDTO.getPassword()));
        medecin.setRole(Roles.MEDECIN);
        medecinRepository.save(medecin);
        return medecin;
    }

    @Override
    public MedecinResponseDTO findById(Long id) {
        return medecinMapper.medecinToMedecinResponseDto(medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medecin not found with id: " + id)));
    }

    @Override
    public MedecinResponseDTO update(Long id, @Valid MedecinDTO medecinDTO) {
        Medecin medecin = medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medecin not found"));
        if (!Objects.equals(medecin.getEmail(), medecinDTO.getEmail()) &&
                utilisateurRepository.existsByEmail(medecinDTO.getEmail())) {
            throw new RuntimeException("User already exists with this email");
        }

        medecin.setEmail(medecinDTO.getEmail());
        medecin.setPassword(passwordEncoder.encode(medecinDTO.getPassword()));
        medecin.setSpecialite(medecinDTO.getSpecialite());
        medecin.setNom(medecinDTO.getNom());
        medecin.setPrenom(medecinDTO.getPrenom());
        medecin.setTelephone(medecinDTO.getTelephone());
        medecinRepository.save(medecin);
        return medecinMapper.medecinToMedecinResponseDto(medecin);
    }

    @Override
    public ResponseEntity<String> deleteById(Long id) {
        Medecin medecin = medecinRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medecin not found"));
        medecinRepository.delete(medecin);
        return ResponseEntity.ok("Medecin deleted successfully");
    }

    @Override
    public List<MedecinResponseDTO> findAll() {
        return medecinMapper.medecinListToMedecinResponseDtoList(medecinRepository.findAll());
    }
}
