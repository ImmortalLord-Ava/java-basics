package dsh.learning.java.exercise8;

public class TestA {
    public static void main(String[] args) {
        A a = new B();

        // ❌ 原来：a.x   -> 报 "不是语句"
        //    原因：读取一个字段不属于"语句"，它只是一个值，没有去处。

        // ✅ 改成打印出来：
        System.out.println("a.x           = " + a.x);            // 字段看声明类型 -> A 的 x
        System.out.println("a.getX()      = " + a.getX());       // 方法看对象     -> B 的 getX
        System.out.println("((B)a).x      = " + ((B) a).x);      // 声明成 B，取 B 的字段
        System.out.println("((B)a).getX() = " + ((B) a).getX()); // B 的 getX

        // 预期输出：1 / 2 / 2 / 2
    }
}
