package dsh.learning.java.exercise10;

public class B extends A{
    private String name = "B";
    @Override
    public void show() {
        System.out.println("B.show name=" + name);
    }
}
