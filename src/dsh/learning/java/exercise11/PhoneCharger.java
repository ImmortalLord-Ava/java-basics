package dsh.learning.java.exercise11;

public class PhoneCharger extends Device{
    public PhoneCharger(){
        super("P01",10);
    }
    @Override
    public double fee() {
        return kwh * 0.8;
    }

    @Override
    public String baseInfo() {
        System.out.println("[编号]:" + getId() + "度数:" + kwh);
    }
}
