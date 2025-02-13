package januar2015.controller;

import januar2015.model.Deltagelse;
import januar2015.model.Kamp;
import januar2015.model.ProfSpiller;
import januar2015.model.Spiller;
import januar2015.storage.Storage;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Controller {
    public static Kamp createKamp(String sted, LocalDate dato, LocalTime tid){
        Kamp kamp = new Kamp(sted, dato, tid);
        Storage.storeKamp(kamp);
        return kamp;
    }

    public static ArrayList<Kamp> getKampe(){
        return Storage.getKampe();
    }

    public static void updateKamp(Kamp kamp, String sted, LocalDate dato, LocalTime tid){
        kamp.setSted(sted);
        kamp.setDato(dato);
        kamp.setTid(tid);
    }

    public static Spiller createSpiller(String navn, int årgang){
        Spiller spiller = new Spiller(navn, årgang);
        Storage.storeSpiller(spiller);
        return spiller;
    }

    public static Spiller createProfSpiller(String navn, int årgang, double kampHonorar){
        Spiller spiller = new ProfSpiller(navn, årgang, kampHonorar);
        Storage.storeSpiller(spiller);
        return spiller;
    }

    public static Deltagelse createDeltagelse(Kamp kamp, boolean afbud, String begrundelse, Spiller spiller){
        Deltagelse deltagelse = kamp.createDeltagelse(afbud, begrundelse, spiller);
        return deltagelse;
    }

    /**
     * Opdaterer sammenhængen mellem spiller og deltagelse så de linker til hinanden
     * Precondition: spiller != null og deltagelse != null
     */
    public static void updateSpillerDeltagelse(Spiller spiller, Deltagelse deltagelse){
        deltagelse.removeSpiller();
        deltagelse.setSpiller(spiller);
    }

    public static ArrayList<Kamp> alleKampe(ArrayList<Kamp> list1, ArrayList<Kamp> list2){
        ArrayList<Kamp> result = new ArrayList<>();

        int i1 = 0;
        int i2 = 0;
        while (i1 < list1.size() && i2 < list2.size()) {
            if (list1.get(i1).compareTo(list2.get(i2)) < 0) {
                result.add(list1.get(i1));
                i1++;
            } else {
                result.add(list2.get(i2));
                i2++; }
        }

        while (i1 < list1.size()) {
            result.add(list1.get(i1));
            i1++;
        }
        while (i2 < list2.size()) {
            result.add(list2.get(i2));
            i2++;
        }
        return result;
    }

    public static void createSomeObjects(){
        Spiller jane = createSpiller("Jane Jensen",1999);
        Spiller lene = createSpiller("Lene Hansen", 2000);
        Spiller mette = createSpiller("Mette Petersen", 1999);
        Spiller sofia = createProfSpiller("Sofia Kjeldsen", 1999, 50);
        Spiller maria = createProfSpiller("Maria Nielsen", 2000, 55);
        Kamp herning = createKamp("Herning", LocalDate.of(2015, 01, 26), LocalTime.of(10, 30));
        Kamp ikast = createKamp("Ikast", LocalDate.of(2015, 01, 27), LocalTime.of(13, 30));

        Deltagelse janesdeltagelseiherning = createDeltagelse(herning,false, "", jane);
        Deltagelse lenesdeltagelseiherning = createDeltagelse(herning,false, "", lene);
        Deltagelse mettesdeltagelseiherning = createDeltagelse(herning,false, "", mette);
        Deltagelse sofiasdeltagelseiherning = createDeltagelse(herning,false, "", sofia);
        Deltagelse mariasdeltagelseiherning = createDeltagelse(herning,false, "", maria);

        Deltagelse janesdeltagelseiikast = createDeltagelse(ikast,false, "", jane);
        Deltagelse lenesdeltagelseiikast = createDeltagelse(ikast,false, "", lene);
        Deltagelse mettesdeltagelseiikast = createDeltagelse(ikast,false, "", mette);
        Deltagelse sofiasdeltagelseiikast = createDeltagelse(ikast,false, "", sofia);
        Deltagelse mariasdeltagelseiikast = createDeltagelse(ikast,false, "", maria);

        janesdeltagelseiherning.setAfbud(true);
        janesdeltagelseiherning.setBegrundelse("Moster Oda har fødselsdag");
        sofiasdeltagelseiikast.setAfbud(true);
        sofiasdeltagelseiikast.setBegrundelse("Dårlig form");
    }
}
