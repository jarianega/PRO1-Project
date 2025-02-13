package opg4;

public class Circle extends Figure{
    private int radius;

    public Circle(int x, int y, int radius) {
        super("Circle", x, y);
        this.radius = radius;
    }

    @Override
    public double area() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public String toString() {
        return super.toString() + "Radius: " + radius;
    }
}
