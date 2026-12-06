package com.stayeasy;

import java.util.Objects;

public class ReservationService {
    private final PasserellePaiement passerellePaiement;

    public ReservationService(PasserellePaiement passerellePaiement) {
        this.passerellePaiement = Objects.requireNonNull(passerellePaiement);
    }

    public double calculerRemboursement(Reservation reservation) {
        return reservation.getHebergement().getPolitiqueAnnulation().calculerRemboursement(reservation);
    }

    public double annuler(Reservation reservation) {
        double montant = calculerRemboursement(reservation);
        if (montant > 0) {
            passerellePaiement.rembourser(reservation.getReferencePaiement(), montant);
        }
        return montant;
    }
}
