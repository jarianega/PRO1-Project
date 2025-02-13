package januar2018.model;

import java.util.ArrayList;

public class Hold {
    private String betegnelse;
    private String holdleder;
    Uddannelse uddannelse;
    private final ArrayList<Tutor> tutorer = new ArrayList<>();

    Hold(String betegnelse, String holdleder) {
        this.betegnelse = betegnelse;
        this.holdleder = holdleder;
    }

    public String getBetegnelse() {
        return betegnelse;
    }

    public String getHoldleder() {
        return holdleder;
    }

    public ArrayList<Tutor> getTutorer() {
        return tutorer;
    }

    public void addTutor(Tutor tutor) {
        tutorer.add(tutor);
        tutor.hold = this;
    }

    public void removeTutor(Tutor tutor) {
        tutorer.remove(tutor);
        tutor.hold = null;
    }

    public double arrangementsPris() {
        double pris = 0;
        for (Tutor tutor : tutorer) {
            pris += tutor.arrangementsPris();
        }
        return pris;
    }

    private boolean harTidsoverlap(Arrangement arrangement) {
        ArrayList<Arrangement> arrangementer = new ArrayList<>();
        for (Tutor tutor : tutorer) {
            arrangementer.addAll(tutor.getArrangementer());
        }

        boolean overlap = false;
        int i = 0;
        while (!overlap && i < arrangementer.size()) {
            Arrangement k = arrangementer.get(i);
            if (k.getDato().isEqual(arrangement.getDato())) {
                if(k.getStartTid().isBefore(arrangement.getSlutTid()) && k.getSlutTid().isAfter(arrangement.getStartTid()))
                overlap = true;
            } else {
                i++;
            }
        }
        return overlap;
    }
}
