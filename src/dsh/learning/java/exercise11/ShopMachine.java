package dsh.learning.java.exercise11;

public class ShopMachine implements Chargeable{
    private final double amount;
    public ShopMachine(double amount){
        this.amount = amount;
    }
    @Override
    public double fee() {
        return amount;
    }
}
