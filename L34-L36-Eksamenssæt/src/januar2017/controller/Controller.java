package januar2017.controller;

import januar2017.model.*;
import januar2017.storage.Storage;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Controller {
    public static Arrangement createArrangement(String navn, boolean offentlig){
        Arrangement arrangement = new Arrangement(navn, offentlig);
        Storage.storeArrangement(arrangement);
        return arrangement;
    }

    public static Reservation createReservation(LocalDateTime start, LocalDateTime slut){
        Reservation reservation = new Reservation(start, slut);
        Storage.storeReservation(reservation);
        return reservation;
    }

    public static Plads createPlads(int nr, Område område){
        Plads plads = new Plads(nr, område);
        Storage.storePlads(plads);
        return plads;
    }

    public static ArrayList<Plads> getPladser(){
        return Storage.getPladser();
    }

    public static Plads createKonsolPlads(int nr, Område område, String type){
        Plads plads = new KonsolPlads(nr, område, type);
        Storage.storePlads(plads);
        return plads;
    }

    public static void addPladsToReservation(Plads plads, Reservation reservation){
        reservation.addPlads(plads);
    }

    public static void addReservationToArrangement(Reservation reservation, Arrangement arrangement){
        arrangement.addReservation(reservation);
    }

    public static void initStorage(){
        Plads plads3 = createPlads(3, Område.STANDARD);
        Plads plads4 = createPlads(4, Område.STANDARD);
        Plads konsolPlads1 = createKonsolPlads(1, Område.VIP,"Playstation 4");
        Plads konsolPlads2 = createKonsolPlads(2, Område.VIP,"Xbox One");
        Plads plads5 = createPlads(5, Område.BØRNE);
        Plads plads1 = createPlads(1, Område.TURNERING);
        Plads plads2 = createPlads(2, Område.TURNERING);

        Arrangement dota = createArrangement("Dota 2 tournament", true);
        Arrangement cs = createArrangement("CS GO tournament", false);

        Reservation reservation1 = createReservation(LocalDateTime.of(2017,8,12,20,0),LocalDateTime.of(2017,8,12,23,0));
        Reservation reservation2 = createReservation(LocalDateTime.of(2017,8,13,20,0),LocalDateTime.of(2017,8,14,6,0));
        Reservation reservation3 = createReservation(LocalDateTime.of(2017,8,14,19,0),LocalDateTime.of(2017,8,15,6,00));

        addPladsToReservation(plads1,reservation1);
        addPladsToReservation(plads2,reservation1);
        addReservationToArrangement(reservation1,dota);

        addPladsToReservation(plads3,reservation2);
        addPladsToReservation(plads4,reservation2);

        addPladsToReservation(konsolPlads2, reservation3);
    }

    public static Plads findPlads(Område område, int nummer){
        Plads plads = null;
        Plads target = new Plads(nummer, område);
        int left = 0;
        int right = getPladser().size()-1;
        while (plads == null && left <= right) {
            int middle = (left + right) / 2;
            Plads k = getPladser().get(middle);
            if (k.compareTo(target) == 0) {
                plads = k;
            } else if (k.compareTo(target) < 0) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return plads;
    }

    public static int reservationsTidPåOmråde(Område område, LocalDateTime fra, LocalDateTime til){
        int samletTid = 0;
        for(Plads plads : getPladser()){
            if(plads.getOmråde() == område){
                samletTid += plads.samletReservationstid(fra,til);
            }
        }
        return samletTid;
    }
}
