package dsh.learning.java.exercise12;

public class Square extends Shape{
    private double side;
    public Square(double side){
        this.side = side;
    }

    @Override
    double area() {
        return side * side;
    }
}
