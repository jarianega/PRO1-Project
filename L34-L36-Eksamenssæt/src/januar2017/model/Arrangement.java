package januar2017.model;

import java.util.ArrayList;

public class Arrangement {
    private String navn;
    private boolean offentlig;
    private ArrayList<Reservation> reservationer = new ArrayList<>();

    public Arrangement(String navn, boolean offentlig) {
        this.navn = navn;
        this.offentlig = offentlig;
    }

    public String getNavn() {
        return navn;
    }

    public boolean isOffentlig() {
        return offentlig;
    }

    public ArrayList<Reservation> getReservationer() {
        return reservationer;
    }

    public void addReservation(Reservation reservation){
        reservationer.add(reservation);
    }

    public int antalReserveredePladser(){
        int pladser = 0;
        for(Reservation reservation : reservationer){
            pladser += reservation.getPladser().size();
        }
        return pladser;
    }
}
