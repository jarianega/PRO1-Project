package ex4;

public class NameApp {
    public static void main(String[] args) {
        Name myName = new Name("Julie","Ariane", "Gerdes");
        System.out.println(myName.getFullName());
        System.out.println(myName.getUsername());
        System.out.println(myName.getInits());
        System.out.println(myName.getCryptoInits(5));
    }
}
