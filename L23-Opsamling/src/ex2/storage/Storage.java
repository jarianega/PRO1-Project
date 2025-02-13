package ex2.storage;

import ex2.model.Arrangement;
import ex2.model.Plads;
import ex2.model.Reservation;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Arrangement> arrangementer = new ArrayList<>();
    private static final ArrayList<Reservation> reservationer = new ArrayList<>();
    private static final ArrayList<Plads> pladser = new ArrayList<>();

    public static void storeArrangement(Arrangement arrangement){
        arrangementer.add(arrangement);
    }

    public static ArrayList<Arrangement> getArrangementer() {
        return arrangementer;
    }

    public static void storeReservation(Reservation reservation){
        reservationer.add(reservation);
    }

    public static ArrayList<Reservation> getReservationer() {
        return reservationer;
    }

    public static void storePlads(Plads plads){
        pladser.add(plads);
    }

    public static ArrayList<Plads> getPladser() {
        return pladser;
    }
}
