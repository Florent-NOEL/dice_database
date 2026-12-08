package com.github.florent_noel.dice_database.domaine.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.List;
import java.util.Set;

@Entity
public class Partie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private StatutPartie statutPartie;
    private LocalDateTime localDateTime;
    @ManyToMany
    @JoinTable(name = "partie_joueur",
            joinColumns = @JoinColumn(name = "partie_id"),
            inverseJoinColumns = @JoinColumn(name = "joueur_id"))
    private Set<Joueur> joueurs;
    @OneToMany(mappedBy = "partie")
    private List<Lancer> lancers;
    public Partie() {
        this.statutPartie = StatutPartie.EN_ATTENTE;
        this.localDateTime = LocalDateTime.now(ZoneId.of("Europe/Paris"));
    }
    public Partie(String nom) {
        this.statutPartie = StatutPartie.EN_ATTENTE;
        this.localDateTime = LocalDateTime.now(ZoneId.of("Europe/Paris"));
        this.nom = nom;
    }

    public void ajouterJoueur(Joueur joueur) {
        if (statutPartie != StatutPartie.EN_ATTENTE) {
            throw new IllegalStateException("Impossible d'ajouter un joueur à une partie démarrée");
        }
        if(joueurs.contains(joueur)) {
            throw new IllegalStateException("joueur Déjà présent");
        }
        joueurs.add(joueur);
    }
    public void demarrer(){
        if(this.statutPartie == StatutPartie.EN_COURS) {
            throw new IllegalStateException("partie déjà en cour");
        }
        this.statutPartie = StatutPartie.EN_COURS;
    }
    public void terminer(){
        if(this.statutPartie == StatutPartie.TERMINEE) {
            throw new IllegalStateException("partie terminer");
        }
    }

    public List<Lancer> getLancers() {
        return lancers;
    }

    public void setLancers(List<Lancer> lancers) {
        this.lancers = lancers;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public StatutPartie getStatutPartie() {
        return statutPartie;
    }

    public void setStatutPartie(StatutPartie statutPartie) {
        this.statutPartie = statutPartie;
    }

    public LocalDateTime getLocalDateTime() {
        return localDateTime;
    }

    public void setLocalDateTime(LocalDateTime localDateTime) {
        this.localDateTime = localDateTime;
    }

    public Set<Joueur> getJoueurs() {
        return joueurs;
    }

    public void setJoueurs(Set<Joueur> joueurs) {
        this.joueurs = joueurs;
    }
}
