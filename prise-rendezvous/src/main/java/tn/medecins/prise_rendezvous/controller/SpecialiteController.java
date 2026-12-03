package tn.medecins.prise_rendezvous.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import tn.medecins.prise_rendezvous.entity.Specialite;
import tn.medecins.prise_rendezvous.service.SpecialiteService;

@RestController
@RequestMapping("/api/specialites")
public class SpecialiteController {
    private final SpecialiteService specialiteService;
public SpecialiteController(
SpecialiteService specialiteService) {
this.specialiteService = specialiteService;
}
@GetMapping
public List<Specialite> getAll() {
return specialiteService.getAllSpecialites();
}   
}
