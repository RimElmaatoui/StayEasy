package com.stayeasy;

public class PayPalLikeAdapter implements PasserellePaiement {
    @Override
    public void rembourser(String referencePaiement, double montant) {
        System.out.printf("[PayPal] Remboursement de %.2f EUR pour %s%n", montant, referencePaiement);
    }
}
