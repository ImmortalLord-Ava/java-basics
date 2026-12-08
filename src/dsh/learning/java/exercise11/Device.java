package dsh.learning.java.exercise11;

public abstract class Device implements Chargeable{
    private final String id;
    private static int count;
    protected double kwh;
    public Device(String id,double kwh){
           this.kwh = kwh;
           this.id = id;
           count++;
    }
    public String baseInfo(){
       return "[编号] 度数:" + kwh;
    }
    abstract public double fee();
    static int count(){
        return count;
    }
}
