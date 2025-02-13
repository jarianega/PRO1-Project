package arrayStudent;

import java.util.Arrays;

public class TestStudent {

    public static void main(String[] args) {
        Student s1 = new Student("Hanne");
        Student s2 = new Student("Margrethe");

        System.out.println(s1.getName());
        System.out.println(s2.getName());

        s1.addGrade(10);
        s1.addGrade(-3);
        s1.addGrade(7);
        System.out.println(s1.getGradeCount());
        System.out.printf("%.1f%n", s1.gradeAverage());
        System.out.println(s1.maxGrade());
        System.out.println(s1.minGrade());
        System.out.println(Arrays.toString(s1.getActualGrades()));
    }
}
