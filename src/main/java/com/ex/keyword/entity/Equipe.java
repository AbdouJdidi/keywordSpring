package com.ex.keyword.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import com.ex.keyword.enumeration.Domaine;

@Entity
public class Equipe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private Domaine domaine;

    @ManyToMany(mappedBy = "equipes")
    private List<Projet> projets = new ArrayList<>();

    // Constructors
    public Equipe() {}

    public Equipe(Integer id, String nom, Domaine domaine) {
        this.id = id;
        this.nom = nom;
        this.domaine = domaine;
    }

    // Getters & Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Domaine getDomaine() {
        return domaine;
    }

    public void setDomaine(Domaine domaine) {
        this.domaine = domaine;
    }

    public List<Projet> getProjets() {
        return projets;
    }

    public void setProjets(List<Projet> projets) {
        this.projets = projets;
    }
}