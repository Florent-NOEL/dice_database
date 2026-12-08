package com.github.florent_noel.dice_database.dto;

import com.github.florent_noel.dice_database.domaine.entity.Lancer;

import java.time.LocalDateTime;
import java.util.List;

public record LancerDto(
        Long id,
        String formule,
        List<Integer> resultats,
        Integer total,
        LocalDateTime localDateTime,
        Long joueurId,
        String joueurPseudo,
        Long partieId
) {

    public static LancerDto from(Lancer lancer) {
        return new LancerDto(
                lancer.getId(),
                lancer.getFormule(),
                lancer.getResultats() == null ? List.of() : List.copyOf(lancer.getResultats()),
                lancer.getTotal(),
                lancer.getLocalDateTime(),
                lancer.getJoueur().getId(),
                lancer.getJoueur().getPseudo(),
                lancer.getPartie().getId()
        );
    }
}
