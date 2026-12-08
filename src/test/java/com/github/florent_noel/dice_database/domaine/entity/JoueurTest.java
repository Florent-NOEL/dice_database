package com.github.florent_noel.dice_database.domaine.entity;

import com.github.florent_noel.dice_database.repository.JoueurRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static org.junit.jupiter.api.Assertions.*;
@DataJpaTest
class JoueurTest {
    @Autowired
    private JoueurRepository joueurRepository;
    private static final Logger log = LoggerFactory.getLogger(JoueurTest.class);
    @Test
    void testPersistanceJoeur(){
        Joueur joueurObject = TestObject.joueurObject();
        Joueur joueur = joueurRepository.save(joueurObject);
        log.debug("Persisted joueurid : " + joueur.getId());
        log.debug("Persisted joueurid : " + joueur.getPseudo());
    }
}