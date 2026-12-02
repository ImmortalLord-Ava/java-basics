package dsh.learning.java.exercise7;

public class ShapeTest {
    double sum = 0;
    Shape max;
    public static void main(String[] args) {
     ShapeTest t = new ShapeTest();
        Shape []sha = {new Circle(2),new Rect(3,6),new Triangle(2,5),new Rect(3,4),new Circle(4)};
     for (int i = 0; i < sha.length; i++) {
            System.out.println(sha[i].area());
            t.sum = t.sum + sha[i].area();
        }
        System.out.println(t.sum);
        for (int j = 0; j < sha.length; j++) {
            if(sha[j].area()>t.max.area()){
                t.max = sha[j];
            }
        }
        System.out.println(t.max.name());
        }
    }

