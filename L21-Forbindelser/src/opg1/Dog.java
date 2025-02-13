package opg1;

public class Dog {
    private int number;
    private String name;
    Person person; // nullable

    public Dog(int number, String name){
        this.number = number;
        this.name = name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public int getNumber() {
        return number;
    }

    public String toString() {
        return "" + number;
    }

    public Person getPerson() {
        return person;
    }
}
