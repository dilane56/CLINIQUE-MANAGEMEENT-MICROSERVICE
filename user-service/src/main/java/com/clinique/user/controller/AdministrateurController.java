package com.clinique.user.controller;

import com.clinique.user.dto.administrateur.AdministrateurDTO;
import com.clinique.user.dto.administrateur.AdministrateurResponseDTO;
import com.clinique.user.model.Administrateur;
import com.clinique.user.service.impl.AdministrateurServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/administrateurs")
public class AdministrateurController {
    private final AdministrateurServiceImpl administrateurService;

    public AdministrateurController(AdministrateurServiceImpl administrateurService) {
        this.administrateurService = administrateurService;
    }

    @PostMapping("/create")
    public ResponseEntity<Administrateur> createAdministrateur(@Valid @RequestBody AdministrateurDTO administrateurDTO) {
        Administrateur administrateur = administrateurService.save(administrateurDTO);
        return ResponseEntity.ok(administrateur);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<AdministrateurResponseDTO>> getAllAdministrateurs() {
        List<AdministrateurResponseDTO> administrateurs = administrateurService.findAll();
        return ResponseEntity.ok(administrateurs);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdministrateurResponseDTO> getAdministrateurById(@PathVariable Long id) {
        AdministrateurResponseDTO administrateur = administrateurService.findById(id);
        return ResponseEntity.ok(administrateur);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdministrateurResponseDTO> updateAdministrateur(@PathVariable Long id,
                                                                           @Valid @RequestBody AdministrateurDTO administrateurDTO) {
        AdministrateurResponseDTO updatedAdministrateur = administrateurService.update(id, administrateurDTO);
        return ResponseEntity.ok(updatedAdministrateur);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<String> deleteAdministrateur(@PathVariable Long id) {
        return administrateurService.deleteById(id);
    }
}
