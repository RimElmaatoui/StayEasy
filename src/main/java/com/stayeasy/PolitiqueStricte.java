package com.stayeasy;

public class PolitiqueStricte implements PolitiqueAnnulation {
    @Override
    public double calculerRemboursement(Reservation reservation) {
        return 0.0;
    }
}
