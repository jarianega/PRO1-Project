package ex2;

public class ChildApp {
    public static void main(String[] args) {
        Child child = new Child(5, false);

        System.out.println(child.getAge());
        child.setAge(10);
        System.out.println(child.getAge());
        System.out.println(child.isMale());
        System.out.println(child.institution());
        System.out.println(child.gender());
        System.out.println(child.team());
    }
}
