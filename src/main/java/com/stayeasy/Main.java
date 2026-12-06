package com.stayeasy;

public class Main {
    public static void main(String[] args) {
        Reservation reservation = new Reservation(
                new Hebergement("Studio flexible", new PolitiqueFlexible()),
                200.0,
                "PAY-001");

        ReservationService service = new ReservationService(new StripeLikeAdapter());
        System.out.println("Remboursement : " + service.annuler(reservation) + " EUR");
    }
}
