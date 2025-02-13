package opg4;

public class Ellipse extends Figure{
    private int megaAxis;
    private int minorAxis;

    public Ellipse(int x, int y, int megaAxis, int minorAxis) {
        super("Ellipse", x, y);
        this.megaAxis = megaAxis;
        this.minorAxis = minorAxis;
    }

    @Override
    public double area() {
        return Math.PI * megaAxis * minorAxis;
    }

    @Override
    public String toString() {
        return super.toString() + "Mega axis: " + megaAxis + ", minor axis: " + minorAxis;
    }
}
