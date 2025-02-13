package ex2.model;

import java.util.ArrayList;

public class Plads {
    private int nr;
    private Område område;
    final ArrayList<Reservation> reservationer = new ArrayList<>();
    private static double standardTimePris = 50;

    public Plads(int nr, Område område){
        this.nr = nr;
        this.område = område;
    }

    public int getNr() {
        return nr;
    }

    public Område getOmråde() {
        return område;
    }

    public ArrayList<Reservation> getReservationer(){
        return new ArrayList<Reservation>(reservationer);
    }

    public static double getStandardTimePris() {
        return standardTimePris;
    }

    public static void setStandardTimePris(double standardTimePris) {
        Plads.standardTimePris = standardTimePris;
    }

    public double pris(int timer){
        double pris = standardTimePris;
        if(område == Område.VIP){
            pris = pris * 1.25;
        }
        if(område == Område.BØRNE){
            pris = pris * 0.8;
        }
        if(område == Område.TURNERING){
            pris = pris * 1.10;
        }
        return pris * timer;
    }
}
