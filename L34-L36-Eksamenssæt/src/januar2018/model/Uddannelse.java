package januar2018.model;

import java.util.ArrayList;

public class Uddannelse {
    private String navn;
    private final ArrayList<Hold> hold = new ArrayList<>();

    public Uddannelse(String navn) {
        this.navn = navn;
    }

    public String getNavn() {
        return navn;
    }

    public ArrayList<Hold> getHold() {
        return new ArrayList<>(hold);
    }

    public void addHold(Hold hold){
        this.hold.add(hold);
        hold.uddannelse = this;
    }

    public Hold createHold(String betegnelse, String holdleder){
        Hold hold = new Hold(betegnelse, holdleder);
        hold.uddannelse = this;
        this.hold.add(hold);
        return hold;
    }

    public ArrayList<String> tutorOversigt(){
        ArrayList<String> tutorOversigt = new ArrayList<>();

        for(Hold hold : hold){
            for(Tutor tutor : hold.getTutorer()){
                tutorOversigt.add(tutor.getNavn() + " " + navn + " " + hold.getBetegnelse() + " " + tutor.getEmail() + " " + hold.getHoldleder());
            }
        }

        return tutorOversigt;
    }
}
