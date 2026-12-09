package dsh.learning.java.exercise11;

public class Test11 {

    public static void main(String[] args) {
        Chargeable[] list = {
                new PhoneCharger(),
                new CarCharger(),
                new ShopMachine(30)
        };

        Billing.print(list);
    }
}