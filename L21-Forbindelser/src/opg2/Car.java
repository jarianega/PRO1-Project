package opg2;

import java.util.ArrayList;

public class Car {
    private String no; //registration number
    private String year; //year of first registration
    private int pricePerDay;
    ArrayList<Rental> rentals = new ArrayList<>();

    public Car(String no, String year){
        this.no = no;
        this.year = year;
    }

    public void setPricePerDay(int price){
        this.pricePerDay = price;
    }

    public int getPricePerDay(){
        return pricePerDay;
    }

    public String getNo() {
        return no;
    }

    public String getYear() {
        return year;
    }

    public ArrayList<Rental> getRentals() {
        return rentals;
    }

    public int longestRental(){
        int longestRental = 0;
        for(Rental rental : rentals){
            int days = rental.getDays();
            if(days > longestRental){
                longestRental = days;
            }
        }
        return longestRental;
    }
}
