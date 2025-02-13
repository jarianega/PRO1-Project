package januar2016.controller;

import januar2016.model.Bane;
import januar2016.model.Medlem;
import januar2016.model.Reservation;
import januar2016.storage.Storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Controller {
    public static Bane createBane(int nummer, String baneInfo){
        Bane bane = new Bane(nummer,baneInfo);
        Storage.storeBane(bane);
        return bane;
    }

    public static ArrayList<Bane> getBaner(){
        return Storage.getBaner();
    }

    public static Medlem createMedlem(String navn, String mobil, String mail){
        Medlem medlem = new Medlem(navn,mobil,mail);
        Storage.storeMedlem(medlem);
        return medlem;
    }

    public static ArrayList<Medlem> getMedlemmer(){
        return Storage.getMedlemmer();
    }

    public static Reservation createReservation(LocalDate dato, LocalTime startTid, Bane bane, Medlem booker, Medlem makker){
        Reservation reservation = new Reservation(dato, startTid, bane, booker, makker);
        return reservation;
    }

    public static void initStorage(){
        Medlem lene = createMedlem("Lene Mikkelsen","12345678","lm@msn.com");
        Medlem finn = createMedlem("Finn Jensen","22331144","fj@msn.com");

        Bane bane1 = createBane(1,"Nord/syd vendt");
        Bane bane2 = createBane(2,"Under Egetræet");
        Bane bane3 = createBane(3,"Med tilskuerpladser");
    }

    public static void writeLedigeTider(LocalDate dato, String filnavn){
        File file = new File("L34-L36-Eksamenssæt/src/controller/" + filnavn);

        try(PrintWriter writer = new PrintWriter(file)){
            for(Bane bane : getBaner()){
                writer.println(bane.getLedigeTiderPaaDag(dato));
            }
        }
        catch (FileNotFoundException e){
            System.out.println(e);
        }
    }

    public static ArrayList<LocalTime> getLedigeTiderPaaDag(Bane bane, LocalDate dato) {
        return bane.getLedigeTiderPaaDag(dato);
    }
}
