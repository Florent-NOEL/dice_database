package com.github.florent_noel.dice_database.domaine.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

@Entity
public class Lancer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String formule;
    private List<Integer> resultats;
    private Integer total;
    private LocalDateTime localDateTime;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Joueur joueur;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Partie partie;

    public Lancer() {
    }

    public Lancer(String formule, List<Integer> resultats, Joueur joueur, Partie partie) {
        this.id = id;
        this.formule = formule;
        this.resultats = resultats;
        this.total = calculTotal(resultats);
        this.localDateTime = LocalDateTime.now(ZoneId.of("Europe/Paris"));
        this.joueur = joueur;
        this.partie = partie;
    }
    public Integer calculTotal(List<Integer> resultats) {
        return resultats.stream().mapToInt(integer -> integer).sum();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFormule() {
        return formule;
    }

    public void setFormule(String formule) {
        this.formule = formule;
    }

    public List<Integer> getResultats() {
        return resultats;
    }

    public void setResultats(List<Integer> resultats) {
        this.resultats = resultats;
    }

    public Integer getTotal() {
        return total;
    }

    public void setTotal(Integer total) {
        this.total = total;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public Joueur getJoueur() {
        return joueur;
    }

    public void setJoueur(Joueur joueur) {
        this.joueur = joueur;
    }

    public Partie getPartie() {
        return partie;
    }

    public void setPartie(Partie partie) {
        this.partie = partie;
    }
}
