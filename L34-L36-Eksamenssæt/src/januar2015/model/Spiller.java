package januar2015.model;

import java.util.ArrayList;

public class Spiller {
    private String navn;
    private int årgang;
    ArrayList<Deltagelse> deltagelser = new ArrayList<>();

    public Spiller(String navn, int årgang) {
        this.navn = navn;
        this.årgang = årgang;
    }

    public String getNavn() {
        return navn;
    }

    public int getÅrgang() {
        return årgang;
    }

    public ArrayList<Deltagelse> getDeltagelser() {
        return deltagelser;
    }

    public double kampHonorar(){
        double kampHonorar = 0;
        int kampe = 0;

        for(int i = 0; i < deltagelser.size(); i++){
            if(!deltagelser.get(i).isAfbud()){
                kampe ++;
            }
        }

        kampHonorar = kampe * 10;

        return kampHonorar;
    }
}
