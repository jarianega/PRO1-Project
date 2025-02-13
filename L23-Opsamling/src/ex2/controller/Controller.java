package ex2.controller;

import ex2.model.Arrangement;
import ex2.model.Område;
import ex2.model.Plads;
import ex2.model.Reservation;
import ex2.storage.Storage;

import java.time.LocalDateTime;

public class Controller {
    public static Arrangement createArrangement(String navn, boolean offentlig){
        Arrangement arrangement = new Arrangement(navn,offentlig);
        Storage.storeArrangement(arrangement);
        return arrangement;
    }

    public static Reservation createReservation(LocalDateTime start, LocalDateTime slut){
        Reservation reservation = new Reservation(start,slut);
        Storage.storeReservation(reservation);
        return reservation;
    }

    public static Plads createPlads(int nr, Område område){
        Plads plads = new Plads(nr,område);
        Storage.storePlads(plads);
        return plads;
    }

    public static void addPladsTilReservation(Plads plads, Reservation reservation){
        reservation.addPlads(plads);
    }

    public static void addReservationTilArrangement(Reservation reservation, Arrangement arrangement){
        arrangement.addReservation(reservation);
    }

    public static void initStorage(){ // burde have været i App-klassen !!
        Plads plads1 = createPlads(1, Område.TURNERING);
        Plads plads2 = createPlads(2, Område.TURNERING);
        Plads plads3 = createPlads(3, Område.STANDARD);
        Plads plads4 = createPlads(4, Område.STANDARD);
        Plads plads5 = createPlads(5, Område.BØRNE);
        Plads plads6 = createPlads(6, Område.VIP);

        Arrangement arrangement1 = createArrangement("Dota 2 tournament", true);
        Arrangement arrangement2 = createArrangement("CS GO tournament",false);

        Reservation reservation1 = createReservation(LocalDateTime.of(2019, 8, 12, 20, 0),
                LocalDateTime.of(2019, 8, 12, 23, 0));
        Reservation reservation2 = createReservation(LocalDateTime.of(2019, 8, 13, 19, 0),
                LocalDateTime.of(2019, 8, 14, 6, 0));
        Reservation reservation3 = createReservation(LocalDateTime.of(2019, 8, 14, 19, 0),
                LocalDateTime.of(2019, 8, 15, 6, 0));

        addPladsTilReservation(plads1, reservation1);
        addPladsTilReservation(plads2, reservation1);
        addReservationTilArrangement(reservation1, arrangement1);

        addPladsTilReservation(plads3, reservation2);
        addPladsTilReservation(plads4, reservation2);

        addPladsTilReservation(plads6, reservation3);
    }
}
