package opg2;

import java.util.ArrayList;

public class Rental {
    private int no;
    private String date;
    private int days; //days of rental
    private ArrayList<Car> cars = new ArrayList<>();

    public Rental(int no, String date, int days){
        this.no = no;
        this.date = date;
        this.days = days;
    }

    public int getNo() {
        return no;
    }

    public String getDate() {
        return date;
    }

    public int getPrice(){
        int totalPrice = 0;
        for(Car car : cars){
            totalPrice += car.getPricePerDay() * days;
        }
        return totalPrice;
    }


    public void setDays(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    public ArrayList<Car> getCars() {
        return cars;
    }

    public void addCar(Car car){
        cars.add(car);
        car.rentals.add(this);
    }

    public void removeCar(Car car){
        cars.remove(car);
        car.rentals.remove(this);
    }
}
