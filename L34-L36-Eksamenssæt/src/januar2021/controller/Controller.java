package januar2021.controller;

import januar2021.model.*;
import januar2021.storage.Storage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class Controller {
    public static Fag createFag(String navn, String klasse) {
        Fag fag = new Fag(navn, klasse);
        Storage.storeFag(fag);
        return fag;
    }

    public static Lektion createLektion(Fag fag, LocalDate dato, LocalTime startTid, String lokale) {
        Lektion lektion = new Lektion(dato, startTid, lokale);
        fag.addLektion(lektion);
        return lektion;
    }

    public static Studerende createStuderende(String navn, String email) {
        Studerende studerende = new Studerende(navn, email);
        Storage.storeStuderende(studerende);
        return studerende;
    }

    public static ArrayList<Fag> getFag() {
        return Storage.getFag();
    }

    public static ArrayList<Studerende> getStuderende() {
        return Storage.getStuderende();
    }

    public static ArrayList<Lektion> getLektioner(Fag fag) {
        for (Fag f : Storage.getFag()) {
            if (f.equals(fag)) {
                return f.getLektioner();
            }
        }
        return null;
    }

    public static ArrayList<Deltagelse> getDeltagelser(Lektion lektion) {
        for (Fag f : Storage.getFag()) {
            for (Lektion l : f.getLektioner()) {
                if (l.equals(lektion)) {
                    return l.getDeltagelser();
                }
            }
        }
        return null;
    }

    public static void opretDeltagelser(Fag fag, ArrayList<Studerende> studerende) {
        for (int i = 0; i < fag.getLektioner().size(); i++) {
            for (int j = 0; j < studerende.size(); j++) {
                fag.getLektioner().get(i).createDeltagelse(studerende.get(j));
            }
        }
    }

    public static ArrayList<Studerende> studerendeTilObservation(int grænse) {
        ArrayList<Studerende> studerendeTilObservation = new ArrayList<>();

        for (Studerende studerende : Storage.getStuderende()) {
            int fraværslektioner = fravær(studerende);
            if (fraværslektioner > grænse) {
                studerendeTilObservation.add(studerende);
            }
        }

        for (int i = 1; i < studerendeTilObservation.size(); i++) {
            Studerende temp = studerendeTilObservation.get(i);
            int j = i;
            while (j > 0 && temp.getNavn().compareTo(studerendeTilObservation.get(j - 1).getNavn()) < 0) {
                studerendeTilObservation.set(j, studerendeTilObservation.get(j - 1));
                j--;
            }
            studerendeTilObservation.set(j, temp);
        }

        return studerendeTilObservation;
    }

    private static int fravær(Studerende studerende) {
        int fraværslektioner = 0;
        for (Deltagelse deltagelse : studerende.getDeltagelser()) {
            if (deltagelse.getStatus() == DeltagerStatus.FRAVÆR) {
                fraværslektioner++;
            }
        }
        return fraværslektioner;
    }

    public static void fraværOmgængere(String[] omgængere, ArrayList<Studerende> megetFravær, String filnavn) {
        File file = new File("L34-L36-Eksamenssæt/src/januar2021/controller/" + filnavn);

        try (PrintWriter writer = new PrintWriter(file)) {
            int i1 = 0;
            int i2 = 0;
            while (i1 < omgængere.length && i2 < megetFravær.size()) {
                if (omgængere[i1].compareTo(megetFravær.get(i2).getNavn()) < 0) {
                    i1++;
                } else if (omgængere[i1].compareTo(megetFravær.get(i2).getNavn()) > 0) {
                    i2++;
                } else {
                    writer.println(megetFravær.get(i2).getNavn() + " " + fravær(megetFravær.get(i2)));
                    i1++;
                    i2++;
                }
            }
        } catch (FileNotFoundException exception) {
            System.out.println(exception);
        }
    }

    public static void initStorage() {
        Studerende peter = createStuderende("Peter Hansen", "ph@stud.dk");
        Studerende tina = createStuderende("Tina Jensen", "tj@stud.dk");
        Studerende sascha = createStuderende("Sascha Petersen", "sp@stud.dk");

        Fag pro1s = createFag("PRO1", "20S");
        Fag pro1t = createFag("PRO1", "20T");
        Fag su1 = createFag("SU1", "20S");

        Lektion lektion1 = createLektion(pro1s, LocalDate.of(2021, 2, 1), LocalTime.of(8, 30), "A1.32");
        Lektion lektion2 = createLektion(pro1s, LocalDate.of(2021, 2, 1), LocalTime.of(10, 30), "A1.32");
        Lektion lektion3 = createLektion(pro1s, LocalDate.of(2021, 2, 3), LocalTime.of(8, 30), "A1.32");
        Lektion lektion4 = createLektion(pro1s, LocalDate.of(2021, 2, 3), LocalTime.of(10, 30), "A1.32");

        opretDeltagelser(pro1s, new ArrayList<>(List.of(peter, tina, sascha)));
    }
}
