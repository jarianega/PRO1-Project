package januar2018.model;

import java.util.ArrayList;

public class Tutor {
    private String navn;
    private String email;
    Hold hold;
    private final ArrayList<Arrangement> arrangementer = new ArrayList<>();

    public Tutor(String navn, String email) {
        this.navn = navn;
        this.email = email;
    }

    public String getNavn() {
        return navn;
    }

    public String getEmail() {
        return email;
    }

    public Hold getHold() {
        return hold;
    }

    public ArrayList<Arrangement> getArrangementer() {
        return new ArrayList<>(arrangementer);
    }

    public void addArrangement(Arrangement arrangement){
        arrangementer.add(arrangement);
    }

    public void removeArrangement(Arrangement arrangement){
        arrangementer.remove(arrangement);
    }

    public double arrangementsPris(){
        double pris = 0;
        for(Arrangement arrangement : arrangementer){
            pris += arrangement.getPris();
        }
        return pris;
    }

    @Override
    public String toString() {
        return navn + " " + email;
    }
}
