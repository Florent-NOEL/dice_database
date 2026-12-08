package com.github.florent_noel.dice_database.repository;

import com.github.florent_noel.dice_database.domaine.entity.Partie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartieRepository extends JpaRepository<Partie, Long> {
}
