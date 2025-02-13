package januar2015.model;

public class ProfSpiller extends Spiller {
    private double kampHonorar;

    public ProfSpiller(String navn, int årgang, double kampHonorar) {
        super(navn, årgang);
        this.kampHonorar = kampHonorar;
    }

    public double getKampHonorar() {
        return kampHonorar;
    }

    public void setKampHonorar(double kampHonorar) {
        this.kampHonorar = kampHonorar;
    }

    @Override
    public double kampHonorar() {
        double afbud = 0;
        for(int i = 0; i < deltagelser.size(); i++){
            if(deltagelser.get(i).isAfbud()){
                afbud ++;
            }
        }

        double kampe = deltagelser.size();
        double procentreduktion = afbud / kampe;

        double kampHonorar = this.kampHonorar * (1 - procentreduktion);

        return kampHonorar;
    }
}
