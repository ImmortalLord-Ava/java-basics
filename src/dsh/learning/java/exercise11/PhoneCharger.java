package dsh.learning.java.exercise11;

public class PhoneCharger extends Device{
    @Override
    public double fee() {
        return kwh * 0.8;
    }
}
