package dsh.learning.java.exercise7;

public class ShapeTest {
    public static void main(String[] args) {
        Shape []sha = {new Circle(2),new Rect(3,6),new Triangle(2,5),new Rect(3,4),new Circle(4)};
        double sum = 0;
        for (int i = 0; i < sha.length; i++) {
            System.out.println(sha[i].area());
            sum = sum + sha[i].area();
        }
        System.out.println(sum);
        Shape max = sha[0];
        for (int j = 1; j < sha.length; j++) {
            if(sha[j].area()>max.area()){
                max = sha[j];
            }
        }
        System.out.println(max.name());
        }
    }

