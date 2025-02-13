package opg3;

public class Test {
    public static void main(String[] args) {
        Car car1 = new Car("12345", "2022");
        car1.setPricePerDay(500);
        Car car2 = new Car("678910", "2021");
        car2.setPricePerDay(200);
        Car car3 = new Car("111213","2020");
        car3.setPricePerDay(500);

        Rental rental1 = new Rental(1,"4-4-2022",20);
        rental1.addCar(car1);
        rental1.addCar(car2);
        Rental rental2 = new Rental(2, "10-5-2022", 10);
        rental2.addCar(car3);

        System.out.println("Pris leje 1: " + rental1.getPrice());
        System.out.println("Pris leje 2: " + rental2.getPrice());
    }
}
