package tn.medecins.prise_rendezvous.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import tn.medecins.prise_rendezvous.dto.CreateMedecinDTO;
import tn.medecins.prise_rendezvous.dto.MedecinDTO;
import tn.medecins.prise_rendezvous.service.MedecinService;

@RestController
@RequestMapping("/api/medecins")
@Tag(name = "Médecins", description = "Gestion des médecins")
public class MedecinController {
    private final MedecinService medecinService;

    public MedecinController(MedecinService medecinService) {
        this.medecinService = medecinService;
    }

    @GetMapping
    public List<MedecinDTO> getAll(
            @RequestParam(required = false) String matricule,
            @RequestParam(required = false) String specialite) {
        return medecinService.getAllDTO(matricule, specialite);
    }

    @GetMapping("/{id}")
    public MedecinDTO getById(@PathVariable Long id) {
        return medecinService.findDTOById(id);
    }

    @PostMapping
    public ResponseEntity<MedecinDTO> create(
            @Valid @RequestBody CreateMedecinDTO dto) {
        MedecinDTO created = medecinService.create(dto);
        return ResponseEntity
                .created(URI.create("/api/medecins/" + created.id()))
                .body(created);
    }
}
