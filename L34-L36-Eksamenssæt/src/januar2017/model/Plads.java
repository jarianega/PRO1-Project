package januar2017.model;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Plads implements Comparable<Plads> {
    private int nr;
    private Område område;
    private static double standardTimePris = 50;
    ArrayList<Reservation> reservationer = new ArrayList<>();

    public Plads(int nr, Område område) {
        this.nr = nr;
        this.område = område;
    }

    public int getNr() {
        return nr;
    }

    public Område getOmråde() {
        return område;
    }

    public static double getStandardTimePris() {
        return standardTimePris;
    }

    public static void setStandardTimePris(int standardTimePris) {
        Plads.standardTimePris = standardTimePris;
    }

    public ArrayList<Reservation> getReservationer() {
        return reservationer;
    }

    public double pris(int timer) {
        double timepris = standardTimePris;

        if (område == Område.VIP) {
            timepris = standardTimePris * 1.25;
        } else if (område == Område.BØRNE) {
            timepris = standardTimePris * (1 - 20);
        } else if (område == Område.TURNERING) {
            timepris = standardTimePris * 1.10;
        }

        return timepris * timer;
    }

    @Override
    public int compareTo(Plads o) {
        if (område.compareTo(o.getOmråde()) == 0) {
            return nr - o.getNr();
        }
        return område.compareTo(o.getOmråde());
    }

    public int samletReservationstid(LocalDateTime fra, LocalDateTime til) {
        int samletTid = 0;
        for (Reservation reservation : reservationer) {
            if (reservation.getSlut().isBefore(til) && fra.isBefore(reservation.getSlut())) {
                if (reservation.getStart().isAfter(fra) && reservation.getSlut().isBefore(til)) {
                    samletTid += ChronoUnit.HOURS.between(reservation.getStart(), reservation.getSlut());
                } else if (reservation.getStart().isAfter(fra) && reservation.getSlut().isAfter(til)) {
                    samletTid += ChronoUnit.HOURS.between(reservation.getStart(), til);
                } else if (reservation.getStart().isBefore(fra) && reservation.getSlut().isBefore(til)) {
                    samletTid += ChronoUnit.HOURS.between(fra, reservation.getSlut());
                } else if (reservation.getStart().isBefore(fra) && reservation.getSlut().isAfter(til)) {
                    samletTid += ChronoUnit.HOURS.between(fra, til);
                }
            }
        }
        return samletTid;
    }

    @Override
    public String toString() {
        return "Plads[" + nr + "," + område + "]";
    }
}
