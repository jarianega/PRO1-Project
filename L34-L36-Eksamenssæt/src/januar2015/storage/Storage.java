package januar2015.storage;

import januar2015.model.Kamp;
import januar2015.model.Spiller;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Kamp> kampe = new ArrayList<>();
    private static final ArrayList<Spiller> spillere = new ArrayList<>();


    public static ArrayList<Kamp> getKampe() {
        return new ArrayList<>(kampe);
    }

    public static void storeKamp(Kamp kamp){
        kampe.add(kamp);
    }


    public static ArrayList<Spiller> getSpillere() {
        return new ArrayList<>(spillere);
    }

    public static void storeSpiller(Spiller spiller){
        spillere.add(spiller);
    }
}
