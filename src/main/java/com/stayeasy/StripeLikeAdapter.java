package com.stayeasy;

public class StripeLikeAdapter implements PasserellePaiement {
    @Override
    public void rembourser(String referencePaiement, double montant) {
        System.out.printf("[Stripe] Remboursement de %.2f EUR pour %s%n", montant, referencePaiement);
    }
}
