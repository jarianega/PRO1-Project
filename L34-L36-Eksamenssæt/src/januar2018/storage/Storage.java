package januar2018.storage;

import januar2018.model.Arrangement;
import januar2018.model.Tutor;
import januar2018.model.Uddannelse;

import java.util.ArrayList;

public abstract class Storage {
    private static final ArrayList<Uddannelse> uddannelser = new ArrayList<>();
    private static final ArrayList<Tutor> tutorer = new ArrayList<>();
    private static final ArrayList<Arrangement> arrangementer = new ArrayList<>();

    public static void storeUddannelse(Uddannelse uddannelse){
        uddannelser.add(uddannelse);
    }

    public static ArrayList<Uddannelse> getUddannelser(){
        return new ArrayList<>(uddannelser);
    }

    public static void storeTutor(Tutor tutor){
        tutorer.add(tutor);
    }

    public static ArrayList<Tutor> getTutorer() {
        return new ArrayList<>(tutorer);
    }

    public static void storeArrangement(Arrangement arrangement){
        arrangementer.add(arrangement);
    }

    public static ArrayList<Arrangement> getArrangementer() {
        return new ArrayList<>(arrangementer);
    }
}
