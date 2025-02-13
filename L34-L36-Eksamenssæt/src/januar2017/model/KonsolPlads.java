package januar2017.model;

public class KonsolPlads extends Plads{
    private String type;

    public KonsolPlads(int nr, Område område, String type) {
        super(nr, område);
        this.type = type;
    }

    public String getType() {
        return type;
    }

    @Override
    public double pris(int timer) {
        double standardTimePris = getStandardTimePris() * 1.25;
        double timepris = standardTimePris;
        Område område = getOmråde();

        if(område == Område.VIP){
            timepris = standardTimePris * 1.25;
        }

        else if(område == Område.BØRNE){
            standardTimePris = getStandardTimePris() * 1.10;
            timepris = standardTimePris * (1 - 20);
        }

        else if(område == Område.TURNERING){
            timepris = standardTimePris * 1.10;
        }

        return timepris * timer;
    }

    @Override
    public String toString() {
        return "Plads[" + getNr() + "," + getOmråde() + "], " + type;
    }
}
