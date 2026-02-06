package shape;

public class square extends shape {
    private double side;
    square(double side)
    {
        setSide(side);
    }
    public double getSide() {
        return side;
    }
    public void setSide(double side) {
        this.side = side;
    }
    void calculateArea()
    {
        System.out.println(" The area of square " + (side * side));
    }
}