package model;

import java.time.LocalTime;
import java.util.ArrayList;

public class Medarbejder {
    private String navn;
    private int antalTimerPrDag;
    private LocalTime typiskMødetid;
    private final ArrayList<Vagt> vagter = new ArrayList<>();
    private final ArrayList<Funktion> funktioner = new ArrayList<>();

    public Medarbejder(String navn, int antalTimerPrDag, LocalTime typiskMødetid) {
        this.navn = navn;
        this.antalTimerPrDag = antalTimerPrDag;
        this.typiskMødetid = typiskMødetid;
    }

    public String getNavn() {
        return navn;
    }

    public int getAntalTimerPrDag() {
        return antalTimerPrDag;
    }

    public LocalTime getTypiskMødetid() {
        return typiskMødetid;
    }

    public ArrayList<Vagt> getVagter() {
        return new ArrayList<>(vagter);
    }

//    public void addVagt(Vagt vagt){
//        vagter.add(vagt);
//        vagt.medarbejdere.add(this);
//    }

    public void addVagt(Vagt vagt){
        for(Vagt v : vagter){
            if(vagt.getTidFra().isBefore(v.getTidTil()) && vagt.getTidTil().isAfter(v.getTidFra())){
                throw new RuntimeException(navn + " har allerede vagten '" + v.getNavn() + "' på dette tidspunkt");
            }
        }
        vagter.add(vagt);
        vagt.medarbejdere.add(this);
    }

    public void removeVagt(Vagt vagt){
        vagter.remove(vagt);
        vagt.medarbejdere.remove(this);
    }

    public ArrayList<Funktion> getFunktioner() {
        return new ArrayList<>(funktioner);
    }

    public void addFunktion(Funktion funktion){
        funktioner.add(funktion);
    }

    public void removeFunktion(Funktion funktion){
        funktioner.remove(funktion);
    }

    @Override
    public String toString() {
        return navn + ", Typisk mødetid: " + typiskMødetid;
    }
}
