package com.clinique.user.controller;

import com.clinique.user.dto.secretaire.SecretaireDTO;
import com.clinique.user.dto.secretaire.SecretaireResponseDTO;
import com.clinique.user.model.Secretaire;
import com.clinique.user.service.impl.SecretaireServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/secretaires")
public class SecretaireController {
    private final SecretaireServiceImpl secretaireService;

    public SecretaireController(SecretaireServiceImpl secretaireService) {
        this.secretaireService = secretaireService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Secretaire> createSecretaire(@Valid @RequestBody SecretaireDTO secretaireDTO) {
        Secretaire secretaire = secretaireService.save(secretaireDTO);
        return ResponseEntity.ok(secretaire);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('MEDECIN')")
    public ResponseEntity<List<SecretaireResponseDTO>> getAllSecretaires() {
        List<SecretaireResponseDTO> secretaires = secretaireService.findAll();
        return ResponseEntity.ok(secretaires);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('MEDECIN') or hasRole('SECRETAIRE')")
    public ResponseEntity<SecretaireResponseDTO> getSecretaireById(@PathVariable Long id) {
        SecretaireResponseDTO secretaire = secretaireService.findById(id);
        return ResponseEntity.ok(secretaire);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('SECRETAIRE')")
    public ResponseEntity<SecretaireResponseDTO> updateSecretaire(@PathVariable Long id, @Valid @RequestBody SecretaireDTO secretaireDTO) {
        SecretaireResponseDTO updatedSecretaire = secretaireService.update(id, secretaireDTO);
        return ResponseEntity.ok(updatedSecretaire);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteSecretaire(@PathVariable Long id) {
        return secretaireService.deleteById(id);
    }
}
