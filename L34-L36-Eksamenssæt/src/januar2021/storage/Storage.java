package januar2021.storage;

import januar2021.model.Fag;
import januar2021.model.Studerende;

import java.util.ArrayList;

public abstract class Storage {
    private static final ArrayList<Fag> fag = new ArrayList<>();
    private static final ArrayList<Studerende> studerende = new ArrayList<>();

    public static void storeFag(Fag fag){
        Storage.fag.add(fag);
    }

    public static ArrayList<Fag> getFag() {
        return new ArrayList<>(fag);
    }

    public static void storeStuderende(Studerende studerende){
        Storage.studerende.add(studerende);
    }

    public static ArrayList<Studerende> getStuderende() {
        return new ArrayList<>(studerende);
    }
}
