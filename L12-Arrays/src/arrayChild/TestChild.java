package arrayChild;

public class TestChild {

    public static void main(String[] args) {
        Child b1 = new Child("Emma");
        Child b2 = new Child("Oliver");

        System.out.println(b1.getName());
        System.out.println(b2.getName());

        b1.addWeight(10);
        b1.addWeight(20);
        b1.addWeight(25);
        b1.addWeight(45);
        System.out.println(b1.getWeightsCount());
        System.out.println(b1.getWeightAtSpecificAge(2));
        System.out.println(b1.getWeightAtSpecificAge(3));
        System.out.println(b1.maxYearlyWeightGain());
    }

}
