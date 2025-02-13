package januar2016.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Medlem {
    private String navn;
    private String mobil;
    private String mail;
    private ArrayList<Reservation> reservationerBooker = new ArrayList<>();
    ArrayList<Reservation> reservationerMakker = new ArrayList<>();

    public Medlem(String navn, String mobil, String mail) {
        this.navn = navn;
        this.mobil = mobil;
        this.mail = mail;
    }

    public String getNavn() {
        return navn;
    }

    public String getMobil() {
        return mobil;
    }

    public String getMail() {
        return mail;
    }

    public ArrayList<Reservation> getReservationerBooker() {
        return reservationerBooker;
    }

    public ArrayList<Reservation> getReservationerMakker() {
        return reservationerMakker;
    }

    public void addReservationBooker(Reservation reservation){
        reservationerBooker.add(reservation);
        reservation.booker = this;
    }

    public void addReservationMakker(Reservation reservation){
        reservationerMakker.add(reservation);
        reservation.makker = this;
    }

    public Reservation createReservation(LocalDate dato, LocalTime startTid, Bane bane, Medlem makker){
        Reservation reservation = new Reservation(dato, startTid, bane, this, makker);
        return reservation;
    }

    public boolean hasAktivReservation(){
        boolean aktivReservation = false;
        LocalDate idag = LocalDate.now();
        LocalDateTime nu = LocalDateTime.now();

        for(Reservation reservationBooker : reservationerBooker){
            if(reservationBooker.getDato().equals(idag)){
                LocalTime startTid = reservationBooker.getStartTid();
                if(ChronoUnit.MINUTES.between(startTid, nu) < 60){
                    aktivReservation = true;
                }
            }
        }
        for(Reservation reservationMakker : reservationerMakker){
            if(reservationMakker.getDato().equals(idag)) {
                LocalTime startTid = reservationMakker.getStartTid();
                if (ChronoUnit.MINUTES.between(startTid, nu) < 60) {
                    aktivReservation = true;
                }
            }
        }

        return aktivReservation;
    }
}
