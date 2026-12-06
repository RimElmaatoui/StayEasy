package com.stayeasy;

public class PolitiqueFlexible implements PolitiqueAnnulation {
    @Override
    public double calculerRemboursement(Reservation reservation) {
        return reservation.getMontant();
    }
}
