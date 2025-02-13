package opg3.storage;

import opg3.model.Newsflash;

import java.util.ArrayList;

public class Storage {
    private static final ArrayList<Newsflash> newsflashes = new ArrayList<>();

    public static ArrayList<Newsflash> getNewsflashes() {
        return newsflashes;
    }

    public static void storeNewsflash(Newsflash newsflash){
        newsflashes.add(newsflash);
    }

    public static void deleteNewsflah(Newsflash newsflash){
        newsflashes.remove(newsflash);
    }
}
