package opg4;

import java.time.LocalDate;
import java.util.ArrayList;

public class Svømmer {
    private String navn;
    private String klub;
    private LocalDate fødselsdag;
    private ArrayList<Double> tider;
    /**
     * Initialiserer en ny svømmer med navn, fødselsdag, klub og tider.
     * Pre: Svømmeren har mindst 2 tider.
     */
    public Svømmer(String navn, LocalDate fødselsdag, String klub, ArrayList<Double> tider){
        this.navn = navn;
        this.fødselsdag = fødselsdag;
        this.klub = klub;
        this.tider = tider;
    }

    public String getNavn(){
        return navn;
    }

    public LocalDate getFødselsdag(){
        return fødselsdag;
    }

    public String getKlub(){
        return klub;
    }

    public ArrayList<Double> getTider(){
        return tider;
    }

    /**
     * Returnerer den hurtigste tid svømmeren har opnået .
     * Pre: Svømmeren har mindst 2 tider .
     */
    public double bedsteTid(){
        double bedsteTid = Double.MAX_VALUE;
        for(int i = 0; i < tider.size(); i++){
            if(tider.get(i) < bedsteTid){
                bedsteTid = tider.get(i);
            }
        }
        return bedsteTid;
    }

    /**
     * Returnerer gennemsnittet af de tider svømmeren har opnået .
     * Pre: Svømmeren har mindst 2 tider .
     . */
    public double gennemsnitsTid(){
        double totalTid = 0;
        for(int i = 0; i < tider.size(); i++){
            totalTid += tider.get(i);
        }
        return totalTid / tider.size();
    }

    /**
     * Returnerer gennemsnittet af de tider svømmeren har
     * opnået, idet den langsomste tid ikke er medregnet .
     * Pre: Svømmeren har mindst 2 tider .
     */
    public double snitUdenDårligste(){
        double dårligsteTid = 0;
        for (Double aDouble : tider) {
            if (aDouble > dårligsteTid) {
                dårligsteTid = aDouble;
            }
        }
        ArrayList<Double> tiderUdenDårligst = new ArrayList<>(tider);
        tiderUdenDårligst.remove(dårligsteTid);
        double totalUdenDårligst = 0;
        for (Double aDouble : tiderUdenDårligst) {
            totalUdenDårligst += aDouble;
        }
        return totalUdenDårligst / tiderUdenDårligst.size();
    }
}
