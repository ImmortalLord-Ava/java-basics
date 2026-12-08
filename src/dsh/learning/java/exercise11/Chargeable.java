package dsh.learning.java.exercise11;

public interface Chargeable {

    double SERVICE_RATE = 1.1;      // 自动 public static final

    double fee();                   // 抽象方法：各实现类自己写

    default double totalFee() {     // 默认方法：通用算法
        return fee() * SERVICE_RATE;
    }
}