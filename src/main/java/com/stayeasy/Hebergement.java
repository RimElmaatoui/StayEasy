package com.stayeasy;

import java.util.Objects;

public class Hebergement {
    private final String nom;
    private final PolitiqueAnnulation politiqueAnnulation;

    public Hebergement(String nom, PolitiqueAnnulation politiqueAnnulation) {
        this.nom = Objects.requireNonNull(nom);
        this.politiqueAnnulation = Objects.requireNonNull(politiqueAnnulation);
    }

    public String getNom() {
        return nom;
    }

    public PolitiqueAnnulation getPolitiqueAnnulation() {
        return politiqueAnnulation;
    }
}
