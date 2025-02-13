package opg3;

public class Gift {
    private String description;
    private double price;
    private Person giver;
    Person receiver; //nullable

    public Gift(String description, double price, Person giver){
        this.description = description;
        this.price = price;
        this.giver = giver;
        giver.giftsGiven.add(this);
    }

    public String getDescription() {
        return description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public Person getGiver() {
        return giver;
    }

    public void setReceiver(Person receiver){
        this.receiver = receiver;
        receiver.giftsReceived.add(this);
    }

    public Person getReceiver() {
        return receiver;
    }
}
