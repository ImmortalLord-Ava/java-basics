package dsh.learning.java.exercise11;

public class CarCharger extends Device{
    public CarCharger(){
        super("C02",15);
    }
    @Override
    public double fee() {
        return kwh * 1.2;
    }
    @Override
    public String baseInfo() {
        System.out.println("[编号]:" + getId() + "度数:" + kwh);
    }
}

