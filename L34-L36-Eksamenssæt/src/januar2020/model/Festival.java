package januar2020.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Festival {
    private String navn;
    private LocalDate fraDato;
    private LocalDate tilDato;
    private ArrayList<Job> jobs = new ArrayList<>();

    public Festival(String navn, LocalDate fraDato, LocalDate tilDato) {
        this.navn = navn;
        this.fraDato = fraDato;
        this.tilDato = tilDato;
    }

    public String getNavn() {
        return navn;
    }

    public LocalDate getFraDato() {
        return fraDato;
    }

    public LocalDate getTilDato() {
        return tilDato;
    }

    public Job createJob(String kode, String beskrivelse, LocalDate dato, int timeHonorar, int antalTimer) {
        Job job = new Job(kode, beskrivelse, dato, timeHonorar, antalTimer);
        jobs.add(job);
        return job;
    }

    public ArrayList<Job> getJobs() {
        return jobs;
    }

    public int budgetteretJobUdgift() {
        int budget = 0;
        for (Job job : jobs) {
            budget += job.getTimeHonorar() * job.getAntalTimer();
        }
        return budget;
    }

    public int realiseretJobUdgift() {
        int udgift = 0;
        for (Job job : jobs) {
            for (Vagt vagt : job.getVagter()) {
                udgift += vagt.getJob().getTimeHonorar() * vagt.getTimer();
            }
        }
        return udgift;
    }

    public ArrayList<String> gaverTilFrivillige() {
        ArrayList<String> gaver = new ArrayList<>();

        int indeks = 0;
        for (Job job : jobs) {
            for(int i = 0; i < job.getVagter().size(); i++){
                for(int j = 0; j < i; j++){
                    if(job.getVagter().get(i).getFrivillig().getNavn().compareTo(job.getVagter().get(j).getFrivillig().getNavn()) < 0){
                        if(job.getVagter().get(i).getFrivillig() instanceof FrivilligForening){
                            gaver.set(indeks, job.getVagter().get(i).getFrivillig().getNavn() + "\n" + ((FrivilligForening) job.getVagter().get(i).getFrivillig()).getAntalPersoner() + "\n" + ((FrivilligForening) job.getVagter().get(i).getFrivillig()).getForeningsNavn());
                        }
                        else {
                            gaver.set(indeks, job.getVagter().get(i).getFrivillig().getNavn() + " 1");
                        }
                        indeks++;
                    }
                }
            }
        }

        return gaver;
    }

    @Override
    public String toString() {
        return navn + " " + fraDato + " " + tilDato;
    }
}
