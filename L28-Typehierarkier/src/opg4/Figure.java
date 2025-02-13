package opg4;

public abstract class Figure {
    private String name;
    private int x;
    private int y;

    public Figure(String name, int x, int y){
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public abstract double area();

    public void move(int dx, int dy){
        x += dx;
        y += dy;
    }

    @Override
    public String toString(){
        return name + ": \nPosition: (" + x + "," + y + ")\n";
    }
}
