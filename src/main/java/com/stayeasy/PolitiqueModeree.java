package com.stayeasy;

public class PolitiqueModeree implements PolitiqueAnnulation {
    @Override
    public double calculerRemboursement(Reservation reservation) {
        return reservation.getMontant() * 0.5;
    }
}
