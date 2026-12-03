package dsh.test.exercise1;

/*
================================================================
重载 vs 重写｜三道题合辑
================================================================

【题 1】A 有 f(Object) 和 f(String)，B 只重写 f(Object)
        A a = new B();  B b = new B();
        ① a.f("x")  ② a.f((Object)"x")  ③ b.f("x")  ④ b.f((Object)"x")

【变式 1】A1 有 f(Object) 和 f(Integer)，B1 只重写 f(Object)
        ① a.f(1)  ② a.f((Object)1)  ③ a.f((Number)1)
        ④ b.f(1)  ⑤ b.f((Object)1)  ⑥ a.f(x)   // x 是 Integer

【变式 2】和变式 1 只差一行：B2 重写的是 f(Integer)

----------------------------------------------------------------
做的方法：先在心里写六行答案，再点运行。
答案在文件最下面（注释里），别提前看。
================================================================
*/

public class T1All {

    // ================= 题 1 =================
    static class A {
        public void f(Object o) { System.out.println("A.f(Object)"); }
        public void f(String s) { System.out.println("A.f(String)"); }
    }

    static class B extends A {
        @Override public void f(Object o) { System.out.println("B.f(Object)"); }
    }

    // ================= 变式 1 =================
    static class A1 {
        public void f(Object o)  { System.out.println("A.f(Object)"); }
        public void f(Integer i) { System.out.println("A.f(Integer)"); }
    }

    static class B1 extends A1 {
        @Override public void f(Object o) { System.out.println("B.f(Object)"); }
    }

    // ================= 变式 2 =================
    static class A2 {
        public void f(Object o)  { System.out.println("A.f(Object)"); }
        public void f(Integer i) { System.out.println("A.f(Integer)"); }
    }

    static class B2 extends A2 {
        @Override public void f(Integer i) { System.out.println("B.f(Integer)"); }
    }

    public static void main(String[] args) {

        System.out.println("========== 题 1 ==========");
        A a = new B();
        System.out.print("① a.f(\"x\")           -> "); a.f("x");
        System.out.print("② a.f((Object)\"x\")   -> "); a.f((Object) "x");
        B b = new B();
        System.out.print("③ b.f(\"x\")           -> "); b.f("x");
        System.out.print("④ b.f((Object)\"x\")   -> "); b.f((Object) "x");

        System.out.println("\n========== 变式 1（B1 重写 f(Object)） ==========");
        A1 a1 = new B1();
        B1 b1 = new B1();
        System.out.print("① a1.f(1)            -> "); a1.f(1);
        System.out.print("② a1.f((Object) 1)   -> "); a1.f((Object) 1);
        System.out.print("③ a1.f((Number) 1)   -> "); a1.f((Number) 1);
        System.out.print("④ b1.f(1)            -> "); b1.f(1);
        System.out.print("⑤ b1.f((Object) 1)   -> "); b1.f((Object) 1);
        Integer x = 1;
        System.out.print("⑥ a1.f(x)            -> "); a1.f(x);

        System.out.println("\n========== 变式 2（B2 重写 f(Integer)） ==========");
        A2 a2 = new B2();
        B2 b2 = new B2();
        System.out.print("① a2.f(1)            -> "); a2.f(1);
        System.out.print("② a2.f((Object) 1)   -> "); a2.f((Object) 1);
        System.out.print("③ a2.f((Number) 1)   -> "); a2.f((Number) 1);
        System.out.print("④ b2.f(1)            -> "); b2.f(1);
        System.out.print("⑤ b2.f((Object) 1)   -> "); b2.f((Object) 1);
        System.out.print("⑥ a2.f(x)            -> "); a2.f(x);
    }
}

/*
================================================================
答案（先自己推，别看）
================================================================

【题 1】
① A.f(String)
② B.f(Object)
③ A.f(String)
④ B.f(Object)
规律：选签名看参数静态类型；f(String) 没被重写 → 永远 A 的。

【变式 1】
① A.f(Integer)   ② B.f(Object)   ③ B.f(Object)
④ A.f(Integer)   ⑤ B.f(Object)   ⑥ A.f(Integer)
规律：挑中 f(Integer) → A；挑中 f(Object) → B。

【变式 2】
① B.f(Integer)   ② A.f(Object)   ③ A.f(Object)
④ B.f(Integer)   ⑤ A.f(Object)   ⑥ B.f(Integer)
规律：和变式 1 完全对调。
================================================================
*/
