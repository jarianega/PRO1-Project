package ex2;

import java.time.LocalDate;
import java.time.Period;

public class Rental {
    private int number;
    private double price;
    private Period days;
    private LocalDate startDate;

    public Rental(int number, double price, int days, LocalDate startDate){
        this.number = number;
        this.price = price;
        this.days = Period.ofDays(days);
        this.startDate = startDate;
    }

    public double getPricePrDay(){
        return this.price;
    }

    /**
     * Pre: days > 0
     */
    public void setDays(int days){
        this.days = Period.ofDays(days);
    }

    public int getDays(){
        return days.getDays();
    }

    public LocalDate getStartDate(){
        return startDate;
    }

    public LocalDate getEndDate(){
        return startDate.plusDays(days.getDays());
    }

    public double getTotalPrice(){
        return price*days.getDays();
    }
}
