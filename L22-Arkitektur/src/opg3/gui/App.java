package opg3.gui;

import javafx.application.Application;
import opg3.controller.Controller;
import opg3.model.Newsflash;

public class App {
    public static void main(String[] args) {
        initStorage();
        Application.launch(GUI.class);
    }

    public static void initStorage(){
        Newsflash newsflash1 = new Newsflash("The queen has retired as regent", "An unexpected move");
        newsflash1.setVersion(1);
        Controller.createNewsflash(newsflash1.getHeader(),newsflash1.getContent());

        Newsflash newsflash2 = new Newsflash("Denmark changing to republic", "Another unexpected move");
        newsflash2.setVersion(1);
        Controller.createNewsflash(newsflash2.getHeader(),newsflash2.getContent());

        Newsflash newsflash3 = new Newsflash("Crown princess Mary new queen", "");
        newsflash3.setVersion(1);
        Controller.createNewsflash(newsflash3.getHeader(),newsflash3.getContent());
    }
}
