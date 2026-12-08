package com.github.florent_noel.dice_database.service;

import com.github.florent_noel.dice_database.domaine.entity.Joueur;
import com.github.florent_noel.dice_database.domaine.entity.Lancer;
import com.github.florent_noel.dice_database.domaine.entity.Partie;
import com.github.florent_noel.dice_database.domaine.repository.JoueurRepository;
import com.github.florent_noel.dice_database.domaine.repository.LancerRepository;
import com.github.florent_noel.dice_database.domaine.repository.PartieRepository;
import com.github.florent_noel.dice_database.dto.JoueurDto;
import com.github.florent_noel.dice_database.dto.LancerDto;
import com.github.florent_noel.dice_database.service.Exception.PartieServiceException;
import jakarta.transaction.Transactional;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import org.slf4j.Logger;

@Service
public class PartieService {
    private final PartieRepository partieRepository;
    private final JoueurRepository joueurRepository;
    private final LancerRepository lancerRepository;

    private static final Logger log = LoggerFactory.getLogger(PartieService.class);

    public PartieService(PartieRepository partieRepository, JoueurRepository joueurRepository, LancerRepository lancerRepository) {
        this.partieRepository = partieRepository;
        this.joueurRepository = joueurRepository;
        this.lancerRepository = lancerRepository;
    }
    @Transactional
    public Joueur creerJoueur(String pseudo){
        Joueur joueur = new Joueur(pseudo);
        Joueur joueurJpaPersisted = joueurRepository.save(joueur);
        log.info("joueur créer :" + joueurJpaPersisted.getId());
        return joueurJpaPersisted;
    }
    @Transactional
    public Partie addJoueur(Long joueurId, Long partieId){
        Joueur joueur = joueurRepository.findById(joueurId).orElseThrow(() -> new PartieServiceException("joueur non trouvé"));
        Partie partie = partieRepository.findById(partieId).orElseThrow(() -> new PartieServiceException("partie non trouvé"));
        partie.ajouterJoueur(joueur);
        return partieRepository.save(partie);
    }

    @Transactional
    public Partie creerPartie(String nom) {
        Partie partie = new Partie(nom);
        Partie partieJpaPersisted = partieRepository.save(partie);
        log.info("partie créer" + partieJpaPersisted.getId().toString());
        return partieJpaPersisted;
    }
    @Transactional
    public Lancer creerLance(String formule, List<Integer> resultats, Long joueurId, Long partieId) {
        Joueur joueur = joueurRepository.findById(joueurId).orElseThrow(() -> new PartieServiceException("joueur non trouvé"));
        Partie partie = partieRepository.findById(partieId).orElseThrow(() -> new PartieServiceException("partie non trouvé"));
        return lancerRepository.save(new Lancer(formule, resultats, joueur, partie));
    }


}
