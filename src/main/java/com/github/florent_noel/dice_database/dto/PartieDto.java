package com.github.florent_noel.dice_database.dto;

import com.github.florent_noel.dice_database.domaine.entity.Partie;
import com.github.florent_noel.dice_database.domaine.entity.StatutPartie;

import java.time.LocalDateTime;
import java.util.List;

public record PartieDto(
        Long id,
        String nom,
        StatutPartie statutPartie,
        LocalDateTime localDateTime,
        List<JoueurDto> joueurs,
        List<LancerDto> lancers
) {

    public static PartieDto from(Partie partie) {
        return new PartieDto(
                partie.getId(),
                partie.getNom(),
                partie.getStatutPartie(),
                partie.getLocalDateTime(),
                partie.getJoueurs() == null ? List.of()
                        : partie.getJoueurs().stream().map(JoueurDto::from).toList(),
                partie.getLancers() == null ? List.of()
                        : partie.getLancers().stream().map(LancerDto::from).toList()
        );
    }
}
