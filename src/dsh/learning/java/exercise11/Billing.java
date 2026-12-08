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
        list[0]= new PhoneCharger("P01",);
        list[1] = new CarCharger();
        list[2] = new ShopMachine();
        public double totalfee(){
            double total = 0;
            for (int i = 0; i < list.length; i++) {
                total = list[i].fee() + total;
            }
            return total;
        }
        static void print(Chargeable[] list){
            for (int i = 0; i < list.length; i++) {
                System.out.println("");
            }
        }

    }
}
