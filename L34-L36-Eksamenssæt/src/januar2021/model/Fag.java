package januar2021.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Fag {
    private String navn;
    private String klasse;
    private final ArrayList<Lektion> lektioner = new ArrayList<>();

    public Fag(String navn, String klasse) {
        this.navn = navn;
        this.klasse = klasse;
    }

    public String getNavn() {
        return navn;
    }

    public String getKlasse() {
        return klasse;
    }

    public ArrayList<Lektion> getLektioner() {
        return new ArrayList<>(lektioner);
    }

    public void addLektion(Lektion lektion) {
        lektioner.add(lektion);
    }

    public void removeLektion(Lektion lektion) {
        lektioner.remove(lektion);
    }

    public ArrayList<Studerende> sygdomPåDato(LocalDate dato) {
        ArrayList<Studerende> sygeStuderende = new ArrayList<>();

        for (Lektion lektion : lektioner) {
            if (lektion.getDato().equals(dato)) {
                for (Deltagelse deltagelse : lektion.getDeltagelser()) {
                    if (deltagelse.getStatus() == DeltagerStatus.SYG) {
                        sygeStuderende.add(deltagelse.getStuderende());
                    }
                }
            }
        }

        return sygeStuderende;
    }

    public Lektion mestFravær() {
        int mestFravær = 0;
        for (Lektion lektion : lektioner) {
            int fravær = lektionsFravær(lektion);
            if (fravær > mestFravær) {
                mestFravær = fravær;
            }
        }

        Lektion lektionMedMestFravær = null;
        int i = 0;
        while (lektionMedMestFravær == null && i < lektioner.size()) {
            Lektion k = lektioner.get(i);
            if (lektionsFravær(k) == mestFravær) {
                lektionMedMestFravær = k;
            } else {
                i++;
            }
        }

        return lektionMedMestFravær;
    }

    private int lektionsFravær(Lektion lektion){
        int fravær = 0;
        for (Deltagelse deltagelse : lektion.getDeltagelser()) {
            if (deltagelse.getStatus() == DeltagerStatus.FRAVÆR) {
                fravær++;
            }
        }
        return fravær;
    }

    @Override
    public String toString() {
        return navn + " " + klasse;
    }
}
