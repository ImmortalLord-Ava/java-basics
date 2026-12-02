package dsh.learning.java.exercise7;

public class Triangle extends Shape{
    private double low;
    private double height;

    public Triangle(double low,double height){
        this.low = low;
        this.height = height;
    }//我忘记我之前的构造器情况了，我之前为啥错来着？

    @Override
    public double area() {
        return low * height / 2;
    }

    @Override
    public String name() {
        return "Triangle";
    }
}
