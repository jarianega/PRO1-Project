package ex2;

import java.time.LocalDate;

public class Person {
    private final String name;
    private final int dayOfBirth; // 1..31
    private final int monthOfBirth; // 1..12
    private final int yearOfBirth; // 1900..2010

    public Person(String name, int yearOfBirth, int monthOfBirth, int dayOfBirth) {
        this.name = name;
        this.dayOfBirth = dayOfBirth;
        this.monthOfBirth = monthOfBirth;
        this.yearOfBirth = yearOfBirth;
    }

    public void printPerson() {
        System.out.println(name + ", born " + yearOfBirth + "-" + monthOfBirth + "-" + dayOfBirth);
    }

    public int calcAge(int yearOfBirth, int monthOfBirth, int dayOfBirth){
        LocalDate date = LocalDate.now();
        int year = date.getYear();
        int month = date.getMonth().getValue();
        int day = date.getDayOfMonth();
        int age = year - yearOfBirth;
        if(month>=1 && month<monthOfBirth){
            return age-1;
        }
        else if(month>monthOfBirth && month<=12){
            return age;
        }
        else if(month==monthOfBirth){
            if(day>=1 && day<dayOfBirth){
                return age-1;
            }
            else if(day>=dayOfBirth && day<=31){
                return age;
            }
            else{
                return -1;
            }
        }
        else{
            return -1;
        }
    }

    public boolean leapYear(int year){
        if(year%4==0){
            if(year%100==0){
                if(year%400==0){
                    return true;
                }
                else {
                    return false;
                }
            }
            else {
                return true;
            }
        }
        else{
            return false;
        }
    }
}
