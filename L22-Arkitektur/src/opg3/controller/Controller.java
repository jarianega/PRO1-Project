package opg3.controller;

import opg3.storage.Storage;
import opg3.model.Newsflash;

public class Controller {
    public static Newsflash createNewsflash(String header, String content){
        Newsflash newsflash = new Newsflash(header, content);
        Storage.storeNewsflash(newsflash);
        return newsflash;
    }

    public static void updateNewsflash(Newsflash newsflash, String header, String content){
        newsflash.setHeader(header);
        newsflash.setContent(content);
        int v = newsflash.getVersion();
        newsflash.setVersion(v+1);
    }

    public static void deleteNewsflash(Newsflash newsflash){
        Storage.deleteNewsflah(newsflash);
    }
}
