package januar2016.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Bane {
    private int nummer;
    private String baneInfo;
    private ArrayList<Reservation> reservationer = new ArrayList<>();

    public Bane(int nummer, String baneInfo) {
        this.nummer = nummer;
        this.baneInfo = baneInfo;
    }

    public int getNummer() {
        return nummer;
    }

    public String getBaneInfo() {
        return baneInfo;
    }

    public ArrayList<Reservation> getReservationer() {
        return new ArrayList<>(reservationer);
    }

//    public void addReservation(Reservation reservation){
//        reservationer.add(reservation);
//        reservation.bane = this;
//    }

    public void addReservation(Reservation reservation){
        boolean found = false;
        int i = 0;
        while(!found && i < reservationer.size()){
            if(reservation.compareTo(reservationer.get(i)) < 0){
                reservationer.add(reservation);
                reservation.bane = this;
                found = true;
            }
            else{
                i++;
            }
        }
    }

    public boolean isLedig(LocalDate dato, LocalTime tid){
        boolean optaget = false;
        int i = 0;
        while (!optaget && i < reservationer.size()) {
            LocalDate kDato = reservationer.get(i).getDato();
            LocalTime kTid = reservationer.get(i).getStartTid();
            if (kDato.equals(dato)){
                if(kTid.equals(tid)){
                    optaget = true;
                }
            } else {
                i++;
            }
        }
        return !optaget;
    }

    public ArrayList<LocalTime> getLedigeTiderPaaDag(LocalDate dato){
        ArrayList<LocalTime> ledigeTider = new ArrayList<>();

        for (int i = 0; i < 17; i++) {
            LocalTime tid = LocalTime.of(i+6, 0);
            if (isLedig(dato, tid)) {
                ledigeTider.add(tid);
            }
        }

        return ledigeTider;
    }

    @Override
    public String toString() {
        return nummer + " " + baneInfo;
    }
}
