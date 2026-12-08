package dsh.learning.java.exercise11;

public abstract class Device implements Chargeable {

    private final String id;        // final：出生时定死
    private static int count;       // static：全类共享
    protected double kwh;

    public Device(String id, double kwh) {
        this.id = id;
        this.kwh = kwh;
        count++;
    }

    public String getId() {
        return id;
    }

    public static int count() {
        return count;
    }

    // 只负责拼字符串，不负责打印
    public String baseInfo() {
        return String.format("[%s] 度数:%.1f", id, kwh);
    }

    @Override
    public abstract double fee();
}