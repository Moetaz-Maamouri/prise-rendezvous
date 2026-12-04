package tn.medecins.prise_rendezvous.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import tn.medecins.prise_rendezvous.dto.CreateRendezVousDTO;
import tn.medecins.prise_rendezvous.dto.RendezVousDTO;
import tn.medecins.prise_rendezvous.entity.RendezVous;
import tn.medecins.prise_rendezvous.service.RendezVousService;

@RestController
@RequestMapping("/api/rendez-vous")
@Tag(name = "Rendez-vous", description = "Gestion des rendez-vous médicaux")
public class RendezVousController {
    private final RendezVousService rendezVousService;

    public RendezVousController(RendezVousService rendezVousService) {
        this.rendezVousService = rendezVousService;
    }

    @PostMapping
    @Operation(
            summary = "Prendre un rendez-vous",
            description = "Réserver un créneau disponible auprès d'un médecin"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Rendez-vous créé"),
            @ApiResponse(responseCode = "400", description = "Données invalides"),
            @ApiResponse(responseCode = "404", description = "Ressource introuvable"),
            @ApiResponse(responseCode = "409", description = "Créneau indisponible")
    })
    public ResponseEntity<RendezVousDTO> create(
            @Valid @RequestBody CreateRendezVousDTO dto) {
        RendezVous rdv = rendezVousService.create(dto.medecinId(), dto.creneauId());
        RendezVousDTO response = new RendezVousDTO(
                rdv.getId(),
                rdv.getDateCreation(),
                rdv.getStatus(),
                rdv.getCreneau().getId()
        );
        return ResponseEntity
                .created(URI.create("/api/rendez-vous/" + rdv.getId()))
                .body(response);
    }
}
