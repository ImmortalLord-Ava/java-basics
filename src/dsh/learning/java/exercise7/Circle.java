package dsh.learning.java.exercise7;

public class Circle extends Shape{
    private double r;
    Circle(double r){
        this.r = r;
    }
    @Override
    public double area() {
        return r * 3.14 * r;
    }
    @Override
    public String name() {
        return "Circle";
    }
}
