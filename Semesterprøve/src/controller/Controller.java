package controller;

import model.Antal;
import model.Funktion;
import model.Medarbejder;
import model.Vagt;
import storage.Storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

public abstract class Controller {
    public static Funktion createFunktion(String navn){
        Funktion funktion = new Funktion(navn);
        Storage.storeFunktion(funktion);
        return funktion;
    }

    public static ArrayList<Funktion> getFunktioner(){
        return Storage.getFunktioner();
    }

    public static Medarbejder createMedarbejder(String navn, int antalTimerPrDag, LocalTime typiskMødetid){
        Medarbejder medarbejder = new Medarbejder(navn, antalTimerPrDag, typiskMødetid);
        Storage.storeMedarbejder(medarbejder);
        return medarbejder;
    }

    public static ArrayList<Medarbejder> getMedarbejdere(){
        return Storage.getMedarbejdere();
    }

    public static Vagt createVagt(String navn, LocalDateTime tidFra, LocalDateTime tilTil){
        Vagt vagt = new Vagt(navn, tidFra, tilTil);
        Storage.storeVagt(vagt);
        return vagt;
    }

    public static ArrayList<Vagt> getVagter(){
        return Storage.getVagter();
    }

    public static Antal createAntal(Vagt vagt, int antal, Funktion funktion){
        Antal a = vagt.createAntal(antal,funktion);
        return a;
    }

    public static ArrayList<Antal> getAntal(){
        ArrayList<Antal> antal = new ArrayList<>();
        for(Vagt vagt : Storage.getVagter()){
            antal.addAll(vagt.getAntal());
        }
        return antal;
    }

    public static void addVagtToMedarbejder(Medarbejder medarbejder, Vagt vagt){
        medarbejder.addVagt(vagt);
    }

    public static void addFunktionToMedarbejder(Medarbejder medarbejder, Funktion funktion){
        medarbejder.addFunktion(funktion);
    }

    public static void initStorage(){
        Funktion filetering = createFunktion("Filetering");
        Funktion grøntsager = createFunktion("Grøntsager");
        Funktion sovs = createFunktion("Sovs og tilbehør");
        Funktion buffet = createFunktion("Buffetopfyldning");

        Medarbejder peter = createMedarbejder("Peter", 6, LocalTime.of(8, 0));
        Medarbejder anne = createMedarbejder("Anne", 8, LocalTime.of(8, 0));
        Medarbejder marie = createMedarbejder("Marie", 6, LocalTime.of(10, 0));
        Medarbejder torben = createMedarbejder("Torben", 8, LocalTime.of(7, 0));

        Vagt ål = createVagt("Røgede ål til medarbejderne", LocalDateTime.of(2022, 6, 24, 8, 0), LocalDateTime.of(2022, 6, 24, 12, 30));

        Antal filet = createAntal(ål, 2, filetering);
        Antal grønt = createAntal(ål, 1, grøntsager);
        Antal s = createAntal(ål, 1, sovs);
        Antal buff = createAntal(ål, 1, buffet);

        addVagtToMedarbejder(peter, ål);
        addVagtToMedarbejder(anne, ål);
        addVagtToMedarbejder(marie, ål);

        addFunktionToMedarbejder(peter, grøntsager);
        addFunktionToMedarbejder(peter, sovs);
        addFunktionToMedarbejder(peter, buffet);
        addFunktionToMedarbejder(anne, grøntsager);
        addFunktionToMedarbejder(anne, sovs);
        addFunktionToMedarbejder(anne, buffet);
        addFunktionToMedarbejder(marie, filetering);
        addFunktionToMedarbejder(marie, grøntsager);
        addFunktionToMedarbejder(marie, buffet);
        addFunktionToMedarbejder(torben, filetering);
        addFunktionToMedarbejder(torben, sovs);
    }

    public static void udskrivVagtplan(Vagt vagt, String filNavn){
        File file = new File("Semesterprøve/src/controller/" + filNavn);

        try(PrintWriter writer = new PrintWriter(file)){
            writer.println("-------------------------------------------------");
            writer.println(vagt.getTidFra() + " (" + vagt.getNavn() + ")");
            writer.println("-------------------------------------------------");
            writer.println();
            writer.println("Funktioner:");
            for(Antal antal : vagt.getAntal()){
                writer.println("  " + antal.getFunktion().getNavn() + "(" + antal.getAntal() + ", " + vagt.antalMedarbejdereMedFunktion(antal.getFunktion()) + " medarbejdere)");
            }
            writer.println();
            writer.print("Medarbejdere:");
            for(Medarbejder medarbejder : vagt.getMedarbejdere()){
                writer.print(" " + medarbejder.getNavn());
            }
            writer.println();
            writer.println("Status: " + vagt.status());
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }
}
