package com.stayeasy;

import java.util.Objects;

public class Reservation {
    private final Hebergement hebergement;
    private final double montant;
    private final String referencePaiement;

    public Reservation(Hebergement hebergement, double montant, String referencePaiement) {
        if (montant < 0) {
            throw new IllegalArgumentException("Le montant ne peut pas etre negatif.");
        }
        this.hebergement = Objects.requireNonNull(hebergement);
        this.montant = montant;
        this.referencePaiement = Objects.requireNonNull(referencePaiement);
    }

    public Hebergement getHebergement() {
        return hebergement;
    }

    public double getMontant() {
        return montant;
    }

    public String getReferencePaiement() {
        return referencePaiement;
    }
}
