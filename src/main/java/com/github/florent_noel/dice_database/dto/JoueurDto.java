package com.github.florent_noel.dice_database.dto;

import com.github.florent_noel.dice_database.domaine.entity.Joueur;

public record JoueurDto(Long id, String pseudo) {

    public static JoueurDto from(Joueur joueur) {
        return new JoueurDto(joueur.getId(), joueur.getPseudo());
    }
}
