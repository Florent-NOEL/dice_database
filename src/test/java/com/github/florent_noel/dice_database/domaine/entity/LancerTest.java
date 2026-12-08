package com.github.florent_noel.dice_database.domaine.entity;

import com.github.florent_noel.dice_database.repository.JoueurRepository;
import com.github.florent_noel.dice_database.repository.LancerRepository;
import com.github.florent_noel.dice_database.repository.PartieRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
@ExtendWith(MockitoExtension.class)
@DataJpaTest
class LancerTest {
    @Autowired
    private LancerRepository lancerRepository;
    @Autowired
    private JoueurRepository joueurRepository;
    @Autowired
    private PartieRepository partieRepository;

    private static final Logger log = LoggerFactory.getLogger(LancerTest.class);
    @Mock
    LancerRepository mockRepo;
    @Test
    void TestPersistanceLance (){
        Joueur joueurObject = TestObject.joueurObject();
        Partie partieObject = TestObject.partieObject();
        Joueur joueur = joueurRepository.save(joueurObject);
        Partie partie = partieRepository.save(partieObject);
        Lancer lancerObject = TestObject.lancerObject(joueur,partie);
        Lancer lancer = lancerRepository.save(lancerObject);
        log.debug("id: "+lancer.getId().toString());
        log.debug("joueur: "+lancer.getJoueur().getPseudo().toString());
        log.debug("partie: "+lancer.getPartie().getNom().toString());
    }
}