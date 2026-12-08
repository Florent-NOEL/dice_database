package com.github.florent_noel.dice_database.dto;

import java.util.List;

public record CreerLancerRequest(String formule, List<Integer> resultats, Long joueurId, Long partieId) {
}
