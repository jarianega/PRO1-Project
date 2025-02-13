package opg4;

public class Square extends Figure{
    private int sideLength;

    public Square(int x, int y, int sideLength) {
        super("Square", x, y);
        this.sideLength = sideLength;
    }

    @Override
    public double area() {
        return sideLength * sideLength;
    }

    @Override
    public String toString() {
        return super.toString() + "Side length: " + sideLength;
    }
}
