package opg4;

public class Rectangle extends Figure{
    private int width;
    private int height;

    public Rectangle(int x, int y, int width, int height) {
        super("Rectangle", x, y);
        this.width = width;
        this.height = height;
    }

    @Override
    public double area() {
        return width * height;
    }

    @Override
    public String toString() {
        return super.toString() + "Width: " + width + ", height: " + height;
    }
}
