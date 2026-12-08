package dsh.learning.java.exercise11;

public abstract interface Chargeable {
    static final double SERVICE_RATE = 1.1;
    abstract double fee();
    public double totalFee(){
        return fee() * SERVICE_RATE;
    }//不是是abstract方法啊。为啥报错。
}
