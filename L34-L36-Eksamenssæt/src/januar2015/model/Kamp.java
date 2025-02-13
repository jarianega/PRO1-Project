package januar2015.model;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

public class Kamp implements Comparable<Kamp> {
    private String sted;
    private LocalDate dato;
    private LocalTime tid;
    private ArrayList<Deltagelse> deltagelser = new ArrayList<>();

    public Kamp(String sted, LocalDate dato, LocalTime tid) {
        this.sted = sted;
        this.dato = dato;
        this.tid = tid;
    }

    public String getSted() {
        return sted;
    }

    public void setSted(String sted) {
        this.sted = sted;
    }

    public LocalDate getDato() {
        return dato;
    }

    public void setDato(LocalDate dato) {
        this.dato = dato;
    }

    public LocalTime getTid() {
        return tid;
    }

    public void setTid(LocalTime tid) {
        this.tid = tid;
    }

    public ArrayList<Deltagelse> getDeltagelser() {
        return deltagelser;
    }

    public Deltagelse createDeltagelse(boolean afbud, String begrundelse, Spiller spiller) {
        Deltagelse deltagelse = new Deltagelse(afbud, begrundelse, spiller);
        deltagelser.add(deltagelse);
        return deltagelse;
    }

    public void addDeltagelse(Deltagelse deltagelse){
        deltagelser.add(deltagelse);
    }

    public ArrayList<String> afbud(){
        ArrayList<String> afbud = new ArrayList<>();

        for(int i = 0; i < deltagelser.size(); i++){
            if(deltagelser.get(i).isAfbud()){
                afbud.add("Spiller: " + deltagelser.get(i).getSpiller().getNavn() +
                        ", begrundelse: " + deltagelser.get(i).getBegrundelse());
            }
        }

        return afbud;
    }

    @Override
    public int compareTo(Kamp o) {
        if(dato.compareTo(o.getDato()) == 0){
            if(tid.compareTo(o.getTid()) == 0){
                return sted.compareTo(o.getSted());
            }
            return tid.compareTo(o.getTid());
        }
        return dato.compareTo(o.getDato());
    }

    public void spillerHonorar(String tekstFil){
        File file = new File(tekstFil);

        try(PrintWriter writer = new PrintWriter(file)){
            for(int i = 0; i < deltagelser.size(); i++){
                Deltagelse deltagelse = deltagelser.get(i);
                if(!deltagelse.isAfbud()){
                    writer.println(deltagelse.getSpiller().getNavn() + ", " + deltagelse.getSpiller().kampHonorar());
                }
            }
        }
        catch (FileNotFoundException exception){
            System.out.println(exception);
        }
    }

    @Override
    public String toString() {
        return sted + "  " + dato + "  " + tid;
    }
}
