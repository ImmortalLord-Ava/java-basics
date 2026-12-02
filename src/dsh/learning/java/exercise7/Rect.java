package dsh.learning.java.exercise7;

public class Rect extends Shape{
    private double length;
    private double width;

    public Rect(double length,double width){
        this.length = length;//上一行加个super（）？还是自动加了？
        this.width = width;
    }//这个时候不写super那父类里面是不是也有空参构造器？那我如果在父类写一个构造器，里面啥也不写也没问题吧。
    @Override
    public double area() {
        return length * width;
    }

    @Override
    public String name() {
        return "Rect";
    }
}
