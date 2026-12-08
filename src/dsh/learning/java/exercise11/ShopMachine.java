package dsh.learning.java.exercise11;

public class ShopMachine implements Chargeable{
    private final double amount;
    public ShopMachine(amount){
        this.amount = 30;
    }
    @Override
    public double fee() {
      return amount;
    }

}
