package opg4;

public class Test {
    public static void main(String[] args) {
        Bag bag = new Bag();
        bag.addItem("vare1");
        bag.addItem("vare1");
        bag.addItem("vare2");
        bag.addItem("vare3");
        bag.addItem("vare4");
        bag.addItem("vare4");

        System.out.println(bag.count("vare1"));
        System.out.println(bag.count("vare2"));
        System.out.println(bag.count("vare3"));
        System.out.println(bag.count("vare4"));
    }
}
