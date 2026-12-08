package com.github.florent_noel.dice_database.controller;

import com.github.florent_noel.dice_database.dto.AjouterJoueurRequest;
import com.github.florent_noel.dice_database.dto.CreerJoueurRequest;
import com.github.florent_noel.dice_database.dto.CreerLancerRequest;
import com.github.florent_noel.dice_database.dto.CreerPartieRequest;
import com.github.florent_noel.dice_database.dto.JoueurDto;
import com.github.florent_noel.dice_database.dto.LancerDto;
import com.github.florent_noel.dice_database.dto.PartieDto;
import com.github.florent_noel.dice_database.service.PartieService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PartieController {

    private final PartieService partieService;

    public PartieController(PartieService partieService) {
        this.partieService = partieService;
    }

    @PostMapping("/creer-joueur")
    @ResponseStatus(HttpStatus.CREATED)
    public JoueurDto creerJoueur(@RequestBody CreerJoueurRequest request) {
        return JoueurDto.from(partieService.creerJoueur(request.pseudo()));
    }

    @PostMapping("/creer-partie")
    @ResponseStatus(HttpStatus.CREATED)
    public PartieDto creerPartie(@RequestBody CreerPartieRequest request) {
        return PartieDto.from(partieService.creerPartie(request.nom()));
    }

    @PostMapping("/ajouter-joueur")
    public PartieDto ajouterJoueur(@RequestBody AjouterJoueurRequest request) {
        return PartieDto.from(partieService.addJoueur(request.joueurId(), request.partieId()));
    }

    @PostMapping("/effectuer-lancers")
    @ResponseStatus(HttpStatus.CREATED)
    public LancerDto creerLancer(@RequestBody CreerLancerRequest request) {
        return LancerDto.from(partieService.creerLance(
                request.formule(), request.resultats(), request.joueurId(), request.partieId()));
    }
}
