package januar2020.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Job {
    private String kode;
    private String beskrivelse;
    private LocalDate dato;
    private int timeHonorar;
    private int antalTimer;
    private ArrayList<Vagt> vagter = new ArrayList<>();

    Job(String kode, String beskrivelse, LocalDate dato, int timeHonorar, int antalTimer) {
        this.kode = kode;
        this.beskrivelse = beskrivelse;
        this.dato = dato;
        this.timeHonorar = timeHonorar;
        this.antalTimer = antalTimer;
    }

    public String getKode() {
        return kode;
    }

    public String getBeskrivelse() {
        return beskrivelse;
    }

    public LocalDate getDato() {
        return dato;
    }

    public int getTimeHonorar() {
        return timeHonorar;
    }

    public int getAntalTimer() {
        return antalTimer;
    }

    public ArrayList<Vagt> getVagter() {
        return vagter;
    }

    public Vagt createVagt(int timer, Frivillig frivillig){
        Vagt vagt = new Vagt(timer, this, frivillig);
        vagter.add(vagt);
        return vagt;
    }

    public int ikkeBesatteTimer(){
        int ikkeBesatteTimer = antalTimer;
        for(Vagt vagt : vagter){
            ikkeBesatteTimer -= vagt.getTimer();
        }
        return ikkeBesatteTimer;
    }

    @Override
    public String toString() {
        return kode + " " + beskrivelse + " " + antalTimer;
    }
}
