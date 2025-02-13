package ex2.model;

import java.util.ArrayList;

public class Arrangement {
    private String navn;
    private boolean offentlig;
    private ArrayList<Reservation> reservationer = new ArrayList<>();

    public Arrangement(String navn, boolean offentlig){
        this.navn = navn;
        this.offentlig = offentlig;
    }

    public ArrayList<Reservation> getReservationer() {
        return new ArrayList<>(reservationer);
    }

    /** Pre: reservationen tilhører ikke et arrangement */
    public void addReservation(Reservation reservation){
        reservationer.add(reservation);
    }

    /** Pre: reservationen tilhører dette arrangement */
    public void removeReservation(Reservation reservation){
        reservationer.remove(reservation);
    }

    public int antalReserveredePladser(){
        int pladser = 0;
        for(Reservation reservation : reservationer){
            pladser += reservation.getPladser().size();
        }
        return pladser;
    }
}
