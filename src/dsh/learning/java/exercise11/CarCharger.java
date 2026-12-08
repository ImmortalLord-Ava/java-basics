package dsh.learning.java.exercise11;

public class CarCharger extends Device{
    @Override
    public double fee() {
        return kwh * 1.2;
    }
}
