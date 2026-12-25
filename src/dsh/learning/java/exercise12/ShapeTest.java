package dsh.learning.java.exercise12;

public class ShapeTest {
    static void main(String[] args) {
        Shape s1 = new Circle(2);
        Shape s2 = new Square(3);
        s1.describe();
        s2.describe();
    }
}
