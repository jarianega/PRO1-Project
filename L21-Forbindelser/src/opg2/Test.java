package opg2;

public class Test {
    public static void main(String[] args) {
        Car car1 = new Car("1","2022");
        car1.setPricePerDay(100);
        Car car2 = new Car("2", "2021");
        car2.setPricePerDay(200);
        Car car3 = new Car("3", "2020");
        Car car4 = new Car("4", "2019");

        Rental rental1 = new Rental(1, "6-4-2022",10);
        Rental rental2 = new Rental(2, "7-4-2022",20);
        Rental rental3 = new Rental(3, "8-4-2022",30);

        rental1.addCar(car1);
        rental1.addCar(car2);
        rental2.addCar(car2);
        rental2.addCar(car3);
        rental3.addCar(car4);

        System.out.println(rental1.getPrice());
        System.out.println(car2.longestRental());
    }
}
