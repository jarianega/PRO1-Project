package januar2020.controller;

import januar2020.model.*;
import januar2020.storage.Storage;

import java.time.LocalDate;
import java.util.ArrayList;

public class Controller {
    public static Festival createFestival(String navn, LocalDate fraDato, LocalDate tilDato) {
        Festival festival = new Festival(navn, fraDato, tilDato);
        Storage.storeFestival(festival);
        return festival;
    }

    public static ArrayList<Festival> getFestivaller() {
        return Storage.getFestivaller();
    }

    public static Frivillig createFrivillig(String navn, String mobil, int maksAntalTimer) {
        Frivillig frivillig = new Frivillig(navn, mobil, maksAntalTimer);
        Storage.storeFrivillig(frivillig);
        return frivillig;
    }

    public static ArrayList<Frivillig> getFrivillige() {
        return Storage.getFrivillige();
    }

    public static FrivilligForening createFrivilligForening(String navn, String mobil, int maksAntalTimer, String foreningsNavn, int antalPersoner) {
        FrivilligForening frivilligForening = new FrivilligForening(navn, mobil, maksAntalTimer, foreningsNavn, antalPersoner);
        Storage.storeFrivillig(frivilligForening);
        return frivilligForening;
    }

    public static void initStorage() {
        Festival northside = createFestival("Northside", LocalDate.of(2020, 6, 4), LocalDate.of(2020, 6, 6));

        Frivillig jane = createFrivillig("Jane Jensen", "12345677", 20);
        Frivillig lone = createFrivillig("Lone Hansen", "78787878", 25);
        Frivillig anders = createFrivillig("Anders Mikkelsen", "55555555", 10);

        FrivilligForening christian = createFrivilligForening("Christian Madsen", "23232323", 100, "Erhvervsakademi Aarhus", 40);

        Job rengøringT1 = northside.createJob("T1", "Rengøring af toilet", LocalDate.of(2020, 6, 4), 100, 5);
        Job rengøringT2 = northside.createJob("T2", "Rengøring af toilet", LocalDate.of(2020, 6, 4), 100, 5);
        Job rengøringT3 = northside.createJob("T3", "Rengøring af toilet", LocalDate.of(2020, 6, 4), 100, 5);
        Job rengøringT4 = northside.createJob("T4", "Rengøring af toilet", LocalDate.of(2020, 6, 5), 100, 5);
        Job rengøringT5 = northside.createJob("T5", "Rengøring af toilet", LocalDate.of(2020, 6, 5), 100, 5);
        Job rengøringT6 = northside.createJob("T6", "Rengøring af toilet", LocalDate.of(2020, 6, 5), 100, 5);
        Job rengøringT7 = northside.createJob("T7", "Rengøring af toilet", LocalDate.of(2020, 6, 6), 100, 5);
        Job rengøringT8 = northside.createJob("T8", "Rengøring af toilet", LocalDate.of(2020, 6, 6), 100, 5);
        Job rengøringT9 = northside.createJob("T9", "Rengøring af toilet", LocalDate.of(2020, 6, 6), 100, 5);
    }

    public static Vagt tagVagt(Job job, Frivillig frivillig, int timer) {
        if (frivillig.ledigeTimer() < timer || job.ikkeBesatteTimer() < timer) {
            throw new RuntimeException("Timeantal overstiger ledige timer hos den frivillige/jobbet");
        }
        return job.createVagt(timer, frivillig);
    }

    public static boolean findFrivillig(Festival festival, String navn) {
        // med arraylisten undgås problemet og det står også i opgaven, at listen skal bruges
        // ArrayList<String> gaver = festival.gaverTilFrivillige();

        boolean found = false;
        for (Job job : festival.getJobs()) {
            int left = 0;
            int right = job.getVagter().size() - 1;
            while (!found && left <= right) {
                int middle = (left + right) / 2;
                String k = job.getVagter().get(middle).getFrivillig().getNavn();
                if (k.equals(navn)) {
                    found = true;
                } else if (k.compareTo(navn) < 0) {
                    right = middle - 1;
                } else {
                    left = middle + 1;
                }
            }
        }
        return found;
    }
}
