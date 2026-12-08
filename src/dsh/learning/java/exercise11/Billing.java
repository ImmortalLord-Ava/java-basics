package dsh.learning.java.exercise11;

public class Billing {

    private Billing() {
    }

    public static double sum(Chargeable[] list) {
        double total = 0;
        for (int i = 0; i < list.length; i++) {
            total += list[i].totalFee();
        }
        return total;
    }

    public static void print(Chargeable[] list) {
        for (int i = 0; i < list.length; i++) {
            Chargeable c = list[i];

            if (c instanceof Device) {
                Device d = (Device) c;
                System.out.printf("%s   基础:%.1f   合计:%.1f%n", d.baseInfo(), c.fee(), c.totalFee());
            } else {
                System.out.printf("小卖部   基础:%.1f   合计:%.1f%n", c.fee(), c.totalFee());
            }
        }

        System.out.printf("总计：%.1f%n", sum(list));
        System.out.println("设备数：" + Device.count());
    }
}