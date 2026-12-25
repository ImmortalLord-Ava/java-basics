package dsh.learning.java.exercise12;

abstract public class Shape {
    abstract double area();
    void describe(){
        System.out.println("area=" + area());
    }
}
