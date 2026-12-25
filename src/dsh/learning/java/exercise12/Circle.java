package dsh.learning.java.exercise12;

public class Circle extends Shape{
    private double r;
    public Circle(double r){
        this.r = r;
    }

    @Override
    double area() {
        return 3.14 * r * r;
    }
}
