package januar2020.storage;

import januar2020.model.Festival;
import januar2020.model.Frivillig;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Festival> festivaller = new ArrayList<>();
    private static final ArrayList<Frivillig> frivillige = new ArrayList<>();

    public static void storeFestival(Festival festival){
        festivaller.add(festival);
    }

    public static ArrayList<Festival> getFestivaller() {
        return new ArrayList<>(festivaller);
    }

    public static void storeFrivillig(Frivillig frivillig){
        frivillige.add(frivillig);
    }

    public static ArrayList<Frivillig> getFrivillige() {
        return new ArrayList<>(frivillige);
    }
}
