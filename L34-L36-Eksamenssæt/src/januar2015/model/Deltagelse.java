package januar2015.model;

public class Deltagelse {
    private boolean afbud;
    private String begrundelse;
    private Spiller spiller;

    Deltagelse(boolean afbud, String begrundelse, Spiller spiller) {
        this.afbud = afbud;
        this.begrundelse = begrundelse;
        this.spiller = spiller;
        spiller.deltagelser.add(this);
    }

    public boolean isAfbud() {
        return afbud;
    }

    public void setAfbud(boolean afbud) {
        this.afbud = afbud;
    }

    public String getBegrundelse() {
        return begrundelse;
    }

    public void setBegrundelse(String begrundelse) {
        this.begrundelse = begrundelse;
    }

    public Spiller getSpiller() {
        return spiller;
    }

    public void removeSpiller(){
        this.spiller.deltagelser.remove(this);
        this.spiller = null;
    }

    public void setSpiller(Spiller spiller){
        this.spiller = spiller;
        spiller.deltagelser.add(this);
    }
}
