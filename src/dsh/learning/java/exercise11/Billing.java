package dsh.learning.java.exercise11;

import dsh.learning.java.exercise8.B;

public class Billing {
    private Billing(){
    }
    private static Billing B = new Billing();//静态方法里面只能调静态结构。
    public static Billing getB(){
        return dsh.learning.java.exercise11.B;
    }//我自己复习了一下饿汉式。
    static double sum(Chargeable[] list){
        PhoneCharger phone = new PhoneCharger();
        CarCharger car = new CarCharger();
        ShopMachine shop = new ShopMachine();
        public double totalfee(){
            double sum = phone.fee() + car.fee() + shop.fee();
            return sum;
        }
        static void print(Chargeable[] list){

        }

    }
}
