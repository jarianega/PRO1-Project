package januar2020.model;

import java.util.ArrayList;

public class Frivillig {
    private String navn;
    private String mobil;
    private int maksAntalTimer;
    ArrayList<Vagt> vagter = new ArrayList<>();

    public Frivillig(String navn, String mobil, int maksAntalTimer) {
        this.navn = navn;
        this.mobil = mobil;
        this.maksAntalTimer = maksAntalTimer;
    }

    public String getNavn() {
        return navn;
    }

    public String getMobil() {
        return mobil;
    }

    public int getMaksAntalTimer() {
        return maksAntalTimer;
    }

    public ArrayList<Vagt> getVagter() {
        return vagter;
    }

    public int ledigeTimer(){
        int ledigeTimer = maksAntalTimer;
        for(Vagt vagt : vagter){
            ledigeTimer -= vagt.getTimer();
        }
        return ledigeTimer;
    }

    @Override
    public String toString() {
        return navn + " " + mobil + " " + maksAntalTimer;
    }
}
