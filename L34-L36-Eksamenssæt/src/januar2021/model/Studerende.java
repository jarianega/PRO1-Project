package januar2021.model;

import java.util.ArrayList;

public class Studerende {
    private String navn;
    private String email;
    ArrayList<Deltagelse> deltagelser = new ArrayList<>();

    public Studerende(String navn, String email) {
        this.navn = navn;
        this.email = email;
    }

    public String getNavn() {
        return navn;
    }

    public String getEmail() {
        return email;
    }

    public ArrayList<Deltagelse> getDeltagelser() {
        return deltagelser;
    }

    public int antalFraværsLektioner(){
        int fraværsLektioner = 0;

        for(Deltagelse deltagelse : deltagelser){
            if(deltagelse.getStatus() == DeltagerStatus.FRAVÆR){
                fraværsLektioner ++;
            }
        }

        return fraværsLektioner;
    }
}
