package opg1d;

public class Test {
    public static void main(String[] args) {
        Person person1 = new Person("navn1","cpr1", "tlf1");
        Person person2 = new Person("navn2","cpr2", "tlf2");

        Dog dog1 = new Dog(1,"navn1");
        Dog dog2 = new Dog(2,"navn2");
        Dog dog3 = new Dog(3,"navn3");
        Dog dog4 = new Dog(4,"navn4");

        dog1.setPerson(person1);
        dog2.setPerson(person1);
        dog3.setPerson(person2);
        dog4.setPerson(person2);

        for(Dog dog : person1.getDogs()){
            System.out.println("Hund " + dog.getNumber() + "'s navn: " + dog.getName() + " og ejer: " + dog.getPerson().getName()
            + ", ejers cpr-nr: " + dog.getPerson().getCpr() + " og tlf.nr: " + dog.getPerson().getPhone());
        }

    }
}
