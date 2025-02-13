package januar2018.gui;

import januar2018.controller.Controller;
import januar2018.model.Uddannelse;

public class App {
    public static void main(String[] args) {
        Controller.initStorage();

        System.out.println("Hold uden tutorer: " + Controller.holdUdenTutorer());
        System.out.println();

        Controller.tutorOversigtTilFil("TutorOversigt.txt");

        System.out.println("Tutoroversigter:");
        for(Uddannelse uddannelse : Controller.getUddannelser()){
            System.out.println(uddannelse.tutorOversigt());
        }

        Gui.launch(Gui.class);
    }
}
