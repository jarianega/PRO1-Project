package opg4;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        ArrayList<Figure> figures = new ArrayList<>(List.of(
                new Square(10, 10, 10),
                new Rectangle(20, 20, 20, 10),
                new Circle(20, 20, 10),
                new Ellipse(30, 30, 30, 20)));

        double totalArea = 0;
        for (Figure figure : figures) {
            System.out.println(figure + "\n");
            figure.move(10, 10);
            System.out.println(figure);
            System.out.println("Area: " + figure.area() + "\n");
            totalArea += figure.area();
            System.out.println("Total area: " + totalArea);
        }
    }
}
