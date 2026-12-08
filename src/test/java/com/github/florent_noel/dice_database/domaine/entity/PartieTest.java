package com.github.florent_noel.dice_database.domaine.entity;

import com.github.florent_noel.dice_database.repository.JoueurRepository;
import com.github.florent_noel.dice_database.repository.LancerRepository;
import com.github.florent_noel.dice_database.repository.PartieRepository;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
class PartieTest {
    @Autowired
    private JoueurRepository joueurRepository;
    @Autowired
    private LancerRepository lancerRepository;
    @Autowired
    private PartieRepository partieRepository;
    private static final Logger log = LoggerFactory.getLogger(PartieTest.class);
    @Test
    void testPersistance(){
        Partie partieObject = TestObject.partieObject();
        Partie partie = partieRepository.save(partieObject);
        StringBuilder logMessage = new StringBuilder();
        logMessage.append("Objet lancer persisté : ")
                .append("id: "+ partie.getId() + " ")
                .append("nom " + partie.getNom() + " ");
        log.debug(logMessage.toString());
    }
}