package dsh.learning.java.exercise11;

public class CarCharger extends Device{
    public CarCharger(){
        super("C02",15);
    }
    @Override
    public double fee() {
        return kwh * 1.2;
    }
}
