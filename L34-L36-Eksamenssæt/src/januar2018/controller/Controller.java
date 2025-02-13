package januar2018.controller;

import januar2018.model.Arrangement;
import januar2018.model.Hold;
import januar2018.model.Tutor;
import januar2018.model.Uddannelse;
import januar2018.storage.Storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Controller {
    public static Uddannelse createUddannelse(String navn){
        Uddannelse uddannelse = new Uddannelse(navn);
        Storage.storeUddannelse(uddannelse);
        return uddannelse;
    }

    public static ArrayList<Uddannelse> getUddannelser(){
        return Storage.getUddannelser();
    }

    public static Tutor createTutor(String navn, String email){
        Tutor tutor = new Tutor(navn, email);
        Storage.storeTutor(tutor);
        return tutor;
    }

    public static ArrayList<Tutor> getTutorer(){
        return Storage.getTutorer();
    }

    public static Arrangement createArrangement(String titel, LocalDate dato, LocalTime startTid, LocalTime slutTid, double pris){
        Arrangement arrangement = new Arrangement(titel, dato, startTid, slutTid, pris);
        Storage.storeArrangement(arrangement);
        return arrangement;
    }

    public static ArrayList<Arrangement> getArrangementer(){
        return Storage.getArrangementer();
    }

    public static Hold createHold(Uddannelse uddannelse, String betegnelse, String holdleder){
        Hold hold = uddannelse.createHold(betegnelse, holdleder);
        return hold;
    }

    public static ArrayList<Hold> getHold(){
        ArrayList<Hold> hold = new ArrayList<>();
        for(Uddannelse uddannelse : Storage.getUddannelser()){
            hold.addAll(uddannelse.getHold());
        }
        return hold;
    }

    public static void addTutorToHold(Hold hold, Tutor tutor){
        hold.addTutor(tutor);
    }

    public static void addArrangementToTutor(Tutor tutor, Arrangement arrangement) {
        ArrayList<Arrangement> arrangementer = new ArrayList<>(tutor.getArrangementer());
        boolean found = false;
        int i = 0;
        while (!found && i < arrangementer.size()) {
            Arrangement k = arrangementer.get(i);
            if (k.getDato().isEqual(arrangement.getDato())) {
                if (k.getStartTid().isBefore(arrangement.getSlutTid()) && k.getSlutTid().isAfter(arrangement.getStartTid())) {
                    found = true;
                }
                else{
                    i++;
                }
            } else {
                i++;
            }
        }

        if (!found) {
            tutor.addArrangement(arrangement);
        } else {
            throw new RuntimeException("Tutor deltager allerede i arrangement på dette tidspunkt");
        }
    }

    public static void removeArrangementFromTutor(Tutor tutor, Arrangement arrangement){
        tutor.removeArrangement(arrangement);
    }

    public static ArrayList<Hold> holdUdenTutorer(){
        ArrayList<Hold> holdUdenTutorer = new ArrayList<>();

        for(Hold hold : getHold()){
            if(hold.getTutorer().size() == 0){
                holdUdenTutorer.add(hold);
            }
        }

        return holdUdenTutorer;
    }

    public static void tutorOversigtTilFil(String filnavn){
        File file = new File("L34-L36-Eksamenssæt/src/januar2018/controller/" + filnavn);

        try(PrintWriter writer = new PrintWriter(file)){
            for(Uddannelse uddannelse : Storage.getUddannelser()){
                for(String line : uddannelse.tutorOversigt())
                writer.println(line);
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }

    public static void initStorage(){
        Uddannelse dmu = createUddannelse("DMU");
        Uddannelse finø = createUddannelse("FINØ");

        Hold md = createHold(dmu,"1dmE17S", "Margrethe Dybdahl");
        Hold kd = createHold(dmu,"1dmE17T", "Kristian Dorland");
        Hold kø = createHold(dmu,"1dmE17U", "Kell Ørhøj");
        Hold kj = createHold(finø,"1fiE17B", "Karen Jensen");

        Tutor anders = createTutor("Anders Hansen", "aaa@students.eaaa.dk");
        Tutor peter = createTutor("Peter Jensen", "ppp@students.eaaa.dk");
        Tutor niels = createTutor("Niels Madsen", "nnn@students.eaaa.dk");
        Tutor lone = createTutor("Lone Andersen", "lll@students.eaaa.dk");
        Tutor mads = createTutor("Mads Miller", "mmm@students.eaaa.dk");

        Arrangement rusfest = createArrangement("Rusfest", LocalDate.of(2017, 8, 31), LocalTime.of(18, 0), LocalTime.of(23, 30), 250);
        Arrangement fodbold = createArrangement("Fodbold", LocalDate.of(2017, 8, 30), LocalTime.of(14, 0), LocalTime.of(17, 30), 100);
        Arrangement brætspil = createArrangement("Brætspil", LocalDate.of(2017, 8, 29), LocalTime.of(12, 0), LocalTime.of(16, 30), 25);
        Arrangement mindeparken = createArrangement("Mindeparken", LocalDate.of(2017, 8, 30), LocalTime.of(18, 0), LocalTime.of(22, 0), 25);

        addTutorToHold(md,anders);
        addTutorToHold(md,lone);
        addTutorToHold(kø, peter);
        addTutorToHold(kø, niels);
        addTutorToHold(kj, mads);

        addArrangementToTutor(anders, rusfest);
        addArrangementToTutor(peter, rusfest);
        addArrangementToTutor(mads, rusfest);
        addArrangementToTutor(niels, fodbold);
        addArrangementToTutor(lone,brætspil);
        addArrangementToTutor(niels,brætspil);
        addArrangementToTutor(mads, mindeparken);
        addArrangementToTutor(anders, mindeparken);
    }
}
