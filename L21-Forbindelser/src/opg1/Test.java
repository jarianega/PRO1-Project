package opg1;

public class Test {
    public static void main(String[] args) {
        Person person1 = new Person("navn1","cpr1", "tlf1");
        Person person2 = new Person("navn2","cpr2", "tlf2");

        Dog dog1 = new Dog(1,"navn1");
        Dog dog2 = new Dog(2,"navn2");
        Dog dog3 = new Dog(3,"navn3");
        Dog dog4 = new Dog(4,"navn4");

        person1.addDog(dog1);
        person1.addDog(dog2);
        person2.addDog(dog3);
        person2.addDog(dog4);

        System.out.println(person1.getName()+ "'s cpr-nr. " + person1.getCpr() + " og tlf.nr. " + person1.getPhone());
        System.out.println(person1.getName() + "'s hunde: " + person1.getDogs());
        for (Dog dog : person1.getDogs()){
            System.out.println("Navn: " + dog.getName() + ", nr. " + dog.getNumber() + " og ejer: " + dog.getPerson().getName());
        }

        System.out.println(person2.getName()+ "'s cpr-nr. " + person2.getCpr() + " og tlf.nr. " + person2.getPhone());
        System.out.println(person2.getName() + "'s hunde: " + person2.getDogs());
        for (Dog dog : person2.getDogs()){
            System.out.println("Navn: " + dog.getName() + ", nr. " + dog.getNumber() + " og ejer: " + dog.getPerson().getName());
        }
    }
}
