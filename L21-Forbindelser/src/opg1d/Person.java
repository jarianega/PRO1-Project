package opg1d;

import java.util.ArrayList;

public class Person {
    private String name;
    private String cpr;
    private String phone;
    final ArrayList<Dog> dogs = new ArrayList<>();

    public Person(String name, String cpr, String phone){
        this.name = name;
        this.cpr = cpr;
        this.phone = phone;
    }

    public String getCpr() {
        return cpr;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    // toString?

    public ArrayList<Dog> getDogs() {
        return dogs;
    }
}
