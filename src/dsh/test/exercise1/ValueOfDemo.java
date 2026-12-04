package dsh.test.exercise1;

/*
================================================================
valueOf 到底 new 不 new｜可运行验证
================================================================
identityHashCode 不是真地址，但同一个对象永远是同一个值，
不同对象几乎不会相同。用它来"看出来是不是同一个对象"。
================================================================
*/
public class ValueOfDemo {
    public static void main(String[] args) {

        // ---------- 1. 127：查表命中，两次拿到同一个对象 ----------
        Integer a = 127;
        Integer b = 127;
        System.out.println("a 的对象标识: " + System.identityHashCode(a));
        System.out.println("b 的对象标识: " + System.identityHashCode(b));
        System.out.println("a == b      : " + (a == b) + "   ← 同一个对象");

        // ---------- 2. 128：超出缓存，各 new 一个 ----------
        Integer c = 128;
        Integer d = 128;
        System.out.println("c 的对象标识: " + System.identityHashCode(c));
        System.out.println("d 的对象标识: " + System.identityHashCode(d));
        System.out.println("c == d      : " + (c == d) + "   ← 两个不同对象");

        // ---------- 3. 手动 new：永远绕开缓存 ----------
        Integer e = new Integer(127);
        System.out.println("e 的对象标识: " + System.identityHashCode(e));
        System.out.println("a == e      : " + (a == e) + "   ← new 出来的一定是新的");

        // ---------- 4. ValueOfDemo 手写一遍 valueOf 的逻辑 ----------
        System.out.println();
        System.out.println("手写 valueOf：");
        Integer x = myValueOf(127);
        Integer y = myValueOf(127);
        System.out.println("127 两次 -> 同一个对象? " + (x == y));

        Integer m = myValueOf(128);
        Integer n = myValueOf(128);
        System.out.println("128 两次 -> 同一个对象? " + (m == n));

        // ---------- 5. 装箱 vs 比较，是两件不同的事 ----------
        System.out.println();
        Integer i6 = 200;          // ← 这一步：装箱，i6 拿到一个对象
        int i7 = 200;              // ← 这个不是对象，只是一个数字
        System.out.println("i6 == i7    : " + (i6 == i7) + "   ← 有 int 参与，拆箱比值");

        Integer i6obj = 200;
        Integer anotherObj = 200;
        System.out.println("i6obj == anotherObj : " + (i6obj == anotherObj) + "   ← 两个对象，比地址");
    }

    // 模拟 Integer.valueOf 的实现
    static Integer myValueOf(int i) {
        if (i >= -128 && i <= 127) {
            return Cache.cache[i + 128];   // 查表，复用
        }
        return new Integer(i);             // 超范围才 new
    }

    static class Cache {
        static final Integer[] cache = new Integer[256];
        static {
            for (int i = 0; i < 256; i++) {
                cache[i] = new Integer(i - 128);
            }
        }
    }
}
