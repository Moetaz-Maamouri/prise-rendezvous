package tn.medecins.prise_rendezvous.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import tn.medecins.prise_rendezvous.dto.CreateSpecialiteDTO;
import tn.medecins.prise_rendezvous.dto.SpecialiteDTO;
import tn.medecins.prise_rendezvous.dto.UpdateSpecialiteDTO;
import tn.medecins.prise_rendezvous.service.SpecialiteService;

@RestController
@RequestMapping("/api/specialites")
@Tag(name = "Spécialités", description = "Gestion des spécialités médicales")
public class SpecialiteController {
    private final SpecialiteService specialiteService;
public SpecialiteController(
SpecialiteService specialiteService) {
this.specialiteService = specialiteService;
}
@GetMapping
public List<SpecialiteDTO> getAll(
        @RequestParam(required = false) String nom) {
    return specialiteService.getAllDTO(nom);
}

@GetMapping("/{id}")
public SpecialiteDTO getById(@PathVariable Long id) {
    return specialiteService.findDTOById(id);
}

@PostMapping
public ResponseEntity<SpecialiteDTO> create(
        @Valid @RequestBody CreateSpecialiteDTO dto) {
    SpecialiteDTO created = specialiteService.create(dto);
    return ResponseEntity
            .created(URI.create("/api/specialites/" + created.id()))
            .body(created);
}

@PutMapping("/{id}")
public SpecialiteDTO update(
        @PathVariable Long id,
        @Valid @RequestBody UpdateSpecialiteDTO dto) {
    return specialiteService.update(id, dto);
}

@DeleteMapping("/{id}")
public ResponseEntity<Void> delete(@PathVariable Long id) {
    specialiteService.delete(id);
    return ResponseEntity.noContent().build();
}
}
