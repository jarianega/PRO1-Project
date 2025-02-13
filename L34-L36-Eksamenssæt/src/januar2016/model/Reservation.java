package januar2016.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Reservation implements Comparable<Reservation>{
    private LocalDate dato;
    private LocalTime startTid;
    Bane bane;
    Medlem booker;
    Medlem makker;

    public Reservation(LocalDate dato, LocalTime startTid, Bane bane, Medlem booker, Medlem makker) {
        this.dato = dato;
        this.startTid = startTid;
        bane.addReservation(this);
        booker.addReservationBooker(this);
        makker.addReservationMakker(this);
    }

    public LocalDate getDato() {
        return dato;
    }

    public LocalTime getStartTid() {
        return startTid;
    }

    public Bane getBane() {
        return bane;
    }

    public Medlem getBooker() {
        return booker;
    }

    public Medlem getMakker() {
        return makker;
    }

    @Override
    public int compareTo(Reservation o) {
        if(dato.isEqual(o.getDato())){
            if(startTid.equals(o.getStartTid())){
                return bane.getNummer()-o.getBane().getNummer();
            }
            return startTid.compareTo(o.getStartTid());
        }
        return dato.compareTo(o.getDato());
    }
}
