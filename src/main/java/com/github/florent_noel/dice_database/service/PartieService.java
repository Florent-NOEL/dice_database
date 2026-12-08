package com.github.florent_noel.dice_database.service;

import com.github.florent_noel.dice_database.domaine.repository.JoueurRepository;
import com.github.florent_noel.dice_database.domaine.repository.LancerRepository;
import com.github.florent_noel.dice_database.domaine.repository.PartieRepository;
import org.springframework.stereotype.Service;

@Service
public class PartieService {
    private final PartieRepository partieRepository;
    private final JoueurRepository joueurRepository;
    private final LancerRepository lancerRepository;

    public PartieService(PartieRepository partieRepository, JoueurRepository joueurRepository, LancerRepository lancerRepository) {
        this.partieRepository = partieRepository;
        this.joueurRepository = joueurRepository;
        this.lancerRepository = lancerRepository;
    }

}
