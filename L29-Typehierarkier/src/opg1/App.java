package opg1;

public class App {
    public static void main(String[] args) {
        Chili chili1 = new Chili("chili1",1000);
        Chili chili2 = new Chili("chili2",3000);
        Chili chili3 = new Chili("chili3",5000);
        Chili chili4 = new Chili("chili4",7000);
        Chili[] chilies = {chili1, chili2, chili3, chili4};

        Filter filter5000 = new Filter5000();

        System.out.println("Average: " + average(chilies,filter5000));
        Chili maxChili = (Chili) max(chilies);
        System.out.println("Max chili: " + maxChili.getName());

        Beer beer1 = new Beer("øl1",1);
        Beer beer2 = new Beer("øl2",2);
        Beer beer3 = new Beer("øl3",3);
        Beer beer4 = new Beer("øl4",4);
        Beer[] beers = {beer1, beer2, beer3, beer4};
        Measurable[] blackFridayMeal = blackFridayMeal(chilies,beers);
        Chili strongestChili = (Chili) blackFridayMeal[0];
        Beer strongestBeer = (Beer) blackFridayMeal[1];
        System.out.println("Black Fridag meal: " + strongestChili.getName() + " and " + strongestBeer.getName());
    }

    public static Measurable[] blackFridayMeal(Measurable[] chilies, Measurable[] beers) {
        return new Measurable[]{max(chilies), max(beers)};
    }

    public static double average(Measurable[] objects, Filter filter) {
        double total = 0;
        for(Measurable object : objects){
            if(filter.accept(object)){
                total += object.getMeasure();
            }
        }
        return total / objects.length; // det er ikke længere length, for der returneres kun objekter med over 5000 i styrke (measure), derfor skal der være en variabel count el.lign. som tælles op hver gang, der findes et objekt, og som total så divideres med
    }

    public static Measurable max(Measurable[] objects) {
        Measurable max = null; // alternativt Measurable maxObject = objects[0];
        double maxMeasure = objects[0].getMeasure();
        for(int i = 0; i < objects.length; i++){
            if(objects[i].getMeasure() > maxMeasure){ // if(objects.[i].getMeasure() > maxObject.getMeasure())
                maxMeasure = objects[i].getMeasure(); // maxObject = objects[i];
            }
            if(objects[i].getMeasure() == maxMeasure){ // og så væk med dette og variablen maxMeasure
                max = objects[i];
            }
        }
        return max;
    }
}
