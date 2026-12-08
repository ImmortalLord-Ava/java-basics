package dsh.learning.java.exercise11;

import dsh.learning.java.exercise8.B;

public class Billing {
    private Billing(){
    }
    static double sum(Chargeable[] list){
        list[0]= new PhoneCharger();
        list[1] = new CarCharger();
        list[2] = new ShopMachine();
        double total = 0;
        for (int i = 0; i < list.length; i++) {
            total = total + list[i].totalFee();
        }
        return total;
    }

        static void print(Chargeable[] list){
            for (int i = 0; i < list.length; i++) {
                if (list[i] instanceof Device){
              ((Device) list[i]).baseInfo();
              //为啥这样写？？？我忘了，我只记得是让编译器读懂，但是不知道为什么了
                    System.out.print("    基础:" + list[i].fee());
                    System.out.print("    合计:" + list[i].totalFee());
                }
                System.out.println("小卖部");
                System.out.print("    基础:" + list[i].fee());
                System.out.print("    合计:" + list[i].totalFee());
    }
            System.out.println("总计:" + Billing.sum(list));
            System.out.println("设备数：" + Device.count());
}}
