package com.clinique.user.controller;

import com.clinique.user.dto.medecin.MedecinDTO;
import com.clinique.user.dto.medecin.MedecinResponseDTO;
import com.clinique.user.model.Medecin;
import com.clinique.user.service.impl.MedecinServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medecins")
public class MedecinController {
    private final MedecinServiceImpl medecinService;

    public MedecinController(MedecinServiceImpl medecinService) {
        this.medecinService = medecinService;
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Medecin> createMedecin(@Valid @RequestBody MedecinDTO medecinDTO) {
        Medecin medecin = medecinService.save(medecinDTO);
        return ResponseEntity.ok(medecin);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('SECRETAIRE')")
    public ResponseEntity<List<MedecinResponseDTO>> getAllMedecins() {
        List<MedecinResponseDTO> medecins = medecinService.findAll();
        return ResponseEntity.ok(medecins);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('MEDECIN') or hasRole('ADMIN') or hasRole('SECRETAIRE')")
    public ResponseEntity<MedecinResponseDTO> getMedecinById(@PathVariable Long id) {
        MedecinResponseDTO medecin = medecinService.findById(id);
        return ResponseEntity.ok(medecin);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('MEDECIN') or hasRole('ADMIN')")
    public ResponseEntity<MedecinResponseDTO> updateMedecin(@PathVariable Long id, @Valid @RequestBody MedecinDTO medecinDTO) {
        MedecinResponseDTO updatedMedecin = medecinService.update(id, medecinDTO);
        return ResponseEntity.ok(updatedMedecin);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteMedecin(@PathVariable Long id) {
        return medecinService.deleteById(id);
    }
}
