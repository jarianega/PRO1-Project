package januar2021.model;

public class Deltagelse {
    private boolean registreret;
    private DeltagerStatus status;
    Lektion lektion;
    private Studerende studerende;

    Deltagelse(Studerende studerende) {
        this.registreret = false;
        this.status = DeltagerStatus.TILSTEDE;
        this.studerende = studerende;
        studerende.deltagelser.add(this);
    }

    public boolean isRegistreret() {
        return registreret;
    }

    public DeltagerStatus getStatus() {
        return status;
    }

    public void setStatus(DeltagerStatus status) {
        this.status = status;
    }

    public Lektion getLektion() {
        return lektion;
    }

    public Studerende getStuderende() {
        return studerende;
    }

    public boolean erRegistreretFraværende(){
        boolean fravær = false;

        if(status == DeltagerStatus.FRAVÆR){
            fravær = true;
        }

        return fravær;
    }

    @Override
    public String toString() {
        return studerende.getNavn() + " " + isRegistreret() + " " + getStatus();
    }
}
