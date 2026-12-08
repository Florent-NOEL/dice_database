package com.github.florent_noel.dice_database.domaine.repository;

import com.github.florent_noel.dice_database.domaine.entity.Joueur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JoueurRepository extends JpaRepository<Joueur, Long> {
}
