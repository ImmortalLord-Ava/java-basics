package dsh.learning.java.exercise11;

public class ShopMachine implements Chargeable{
    private final double amount;

    @Override
    public double fee() {
        return amount;
    }
}
