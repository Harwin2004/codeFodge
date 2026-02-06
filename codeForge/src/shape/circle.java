package shape;

public class circle extends shape {
    private double radius;
    circle(double radius)
    {
        setRadius(radius);

    }
    public double getRadius()
    {
        return radius;
    }
    public void setRadius(double radius)
    {
        this.radius=radius;

    }
    void calculateArea()
    {
        double area=3.14*radius*radius;
        System.out.println(" The area of circle "+area);
    }
}
