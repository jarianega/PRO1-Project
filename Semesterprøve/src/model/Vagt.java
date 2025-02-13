package model;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class Vagt {
    private String navn;
    private LocalDateTime tidFra;
    private LocalDateTime tidTil;
    final ArrayList<Medarbejder> medarbejdere = new ArrayList<>();
    private final ArrayList<Antal> antal = new ArrayList<>();

    public Vagt(String navn, LocalDateTime tidFra, LocalDateTime tilTil) {
        this.navn = navn;
        this.tidFra = tidFra;
        this.tidTil = tilTil;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDateTime getTidFra() {
        return tidFra;
    }

    public LocalDateTime getTidTil() {
        return tidTil;
    }

    public ArrayList<Medarbejder> getMedarbejdere() {
        return new ArrayList<>(medarbejdere);
    }

    public ArrayList<Antal> getAntal() {
        return antal;
    }

    public Antal createAntal(int antal, Funktion funktion) {
        Antal a = new Antal(antal, funktion);
        this.antal.add(a);
        return a;
    }

    public Medarbejder findMedarbejder(LocalTime tidspunkt, int antalTimer) {
        Medarbejder medarbejder = null;
        int i = 0;
        while (medarbejder == null && i < medarbejdere.size()) {
            Medarbejder k = medarbejdere.get(i);
            if (k.getTypiskMødetid().equals(tidspunkt) && k.getAntalTimerPrDag() >= antalTimer) {
                medarbejder = k;
            } else {
                i++;
            }
        }
        return medarbejder;
    }

    public int beregnTimeForbrug() {
        long vagtensVarighed = ChronoUnit.MINUTES.between(tidFra, tidTil);
        long timeForburg = medarbejdere.size() * vagtensVarighed;
        return (int) Math.round(timeForburg / 60.0);
    }

    public int antalMedarbejdereMedFunktion(Funktion funktion) {
        int medarbejdereMedFunktion = 0;
        for (Medarbejder medarbejder : medarbejdere) {
            for (Funktion f : medarbejder.getFunktioner()) {
                if (f.equals(funktion)) {
                    medarbejdereMedFunktion++;
                }
            }
        }
        return medarbejdereMedFunktion;
    }

    public Medarbejder[] skalAdviseresOmMødetid() {
        Medarbejder[] skalAdviseresTemp = new Medarbejder[medarbejdere.size()];
        int i = 0;
        for (Medarbejder medarbejder : medarbejdere) {
            if (medarbejder.getTypiskMødetid().isAfter(LocalTime.from(tidFra))) {
                skalAdviseresTemp[i] = medarbejder;
                i++;
            }
        }

        Medarbejder[] skalAdviseres = new Medarbejder[i];
        int k = 0;
        for (int j = 0; j < i; j++) {
            if (skalAdviseresTemp[j] != null) {
                skalAdviseres[k] = skalAdviseresTemp[j];
                k++;
            }
        }

        return skalAdviseres;
    }

    public String status() {
        String ressourcer = "Ressourcer tildelt";
        int i = 0;
        while (ressourcer.equals("Ressourcer tildelt") && i < antal.size()) {
            if (mangler(antal.get(i).getAntal(), antal.get(i).getFunktion())) {
                ressourcer = "Manglende ressourcer";
            }
            else {
                i++;
            }
        }
        return ressourcer;
    }

    private boolean mangler(int krævetAntal, Funktion funktion){
        boolean mangler = false;
        int j = 0;
        while (!mangler && j < medarbejdere.size()) {
            if (antalMedarbejdereMedFunktion(funktion) < krævetAntal) {
                mangler = true;
            }
            else {
                j++;
            }
        }
        return mangler;
    }

    @Override
    public String toString() {
        return navn;
    }
}
