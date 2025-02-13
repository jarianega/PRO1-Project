package ex1;

public class CarApp {

    public static void main(String[] args) {
        Car myCar = new Car("VW UP", "White", "AB 12.345");
        System.out.println(myCar.getBrand() + ", " + myCar.getColor());
        System.out.println(myCar.getKm());
        System.out.println();

        myCar.setKm(5000);
        System.out.println(myCar.getKm());
        System.out.println();

        Car newCar = new Car("Citroën", "Black", "DC 67.891");
        System.out.println("Brand: " + newCar.getBrand());
        System.out.println("Color: " + newCar.getColor());
        newCar.setKm(200);
        System.out.println();
        System.out.println(newCar.getBrand() + ", " + newCar.getColor());
        System.out.println(newCar.getRegistrationNumber());
        System.out.println(newCar.getKm());

    }
}
