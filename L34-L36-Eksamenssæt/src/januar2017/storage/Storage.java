package januar2017.storage;

import januar2017.model.Arrangement;
import januar2017.model.Plads;
import januar2017.model.Reservation;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Arrangement> arrangementer = new ArrayList<>();
    private static final ArrayList<Reservation> reservationer = new ArrayList<>();
    private static final ArrayList<Plads> pladser = new ArrayList<>();

    public static void storeArrangement(Arrangement arrangement){
        arrangementer.add(arrangement);
    }

    public static ArrayList<Arrangement> getArrangementer(){
        return new ArrayList<>(arrangementer);
    }

    public static void storeReservation(Reservation reservation){
        reservationer.add(reservation);
    }

    public static ArrayList<Reservation> getReservationer(){
        return new ArrayList<>(reservationer);
    }

    public static void storePlads(Plads plads){
        pladser.add(plads);
    }

    public static ArrayList<Plads> getPladser(){
        return new ArrayList<>(pladser);
    }
}
