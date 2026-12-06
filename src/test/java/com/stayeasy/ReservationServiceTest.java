package com.stayeasy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ReservationServiceTest {
    @Test
    void appliqueLesTroisPolitiquesDeRemboursement() {
        ReservationService service = new ReservationService((reference, montant) -> { });

        assertEquals(200.0, service.calculerRemboursement(reservation(new PolitiqueFlexible())), 0.0001);
        assertEquals(100.0, service.calculerRemboursement(reservation(new PolitiqueModeree())), 0.0001);
        assertEquals(0.0, service.calculerRemboursement(reservation(new PolitiqueStricte())), 0.0001);
    }

    @Test
    void annuleEtRetourneLeMontant() {
        ReservationService service = new ReservationService((reference, montant) -> { });

        assertEquals(200.0, service.annuler(reservation(new PolitiqueFlexible())), 0.0001);
    }

    @Test
    void refuseUnMontantNegatif() {
        Hebergement hebergement = new Hebergement("Test", new PolitiqueFlexible());

        assertThrows(IllegalArgumentException.class,
                () -> new Reservation(hebergement, -1.0, "PAY-ERROR"));
    }

    private Reservation reservation(PolitiqueAnnulation politique) {
        return new Reservation(new Hebergement("Test", politique), 200.0, "PAY-TEST");
    }
}
