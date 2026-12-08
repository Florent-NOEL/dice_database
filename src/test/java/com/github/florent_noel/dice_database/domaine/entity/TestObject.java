package com.github.florent_noel.dice_database.domaine.entity;

import java.util.ArrayList;
import java.util.List;

public class TestObject {
    public static Partie partieObject() {
        return new Partie("test Partie");
    }
    public static Joueur joueurObject(){
        return new Joueur("testpseudo");
    }
    public static Lancer lancerObject(Joueur joueur, Partie partie){
        String formule = "2d6";
        List<Integer> resultats = new ArrayList<>();
        resultats.add(3);
        resultats.add(5);
        return new Lancer(formule, resultats, joueur, partie);
    }
}
