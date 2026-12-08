package com.github.florent_noel.dice_database.domaine.repository;

import com.github.florent_noel.dice_database.domaine.entity.Lancer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LancerRepository extends JpaRepository<Lancer, Long> {
}
