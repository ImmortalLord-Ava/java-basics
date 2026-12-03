package dsh.learning.java.exercise10;

public class A {
    public A() {
        show();
    }      // 父类构造器里调 show()
    public void show() {
        System.out.println("A.show");
    }
}
