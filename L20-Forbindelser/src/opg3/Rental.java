package opg3;

import java.util.ArrayList;

public class Rental {
    private int no;
    private String date;
    private int days;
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

    public void addCar(Car car){
        cars.add(car);
    }

    public int getPrice(){
        int price = 0;
        for(int i = 0; i < cars.size(); i++){
                price += cars.get(i).getPricePerDay();
        }
        return price * days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }


}
