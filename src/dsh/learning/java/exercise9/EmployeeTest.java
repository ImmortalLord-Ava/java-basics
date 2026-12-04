package dsh.learning.java.exercise9;

public class EmployeeTest {
    public static void main(String[] args) {
        Employee[] yee = {new Manager(1000,200,"技术部"),new Worker(20,10),new Worker(15,8),new Worker(16,10),new Manager(5000,2000,"财务部"),new Manager(10000,4000,"技术部")};
           double sum = 0;
        for (int i = 0; i < yee.length; i++) {
            sum = sum + yee[i].salary();
        }
        System.out.println("总工资 = " + sum);
        for (int j = 0; j < yee.length; j++) {
            if(yee[j] instanceof Manager){
                System.out.println(((Manager) yee[j]).getDept());//提问；既然已经验证是manager了那为什么还要加括号
            }/*解答；
            因为 instanceof 只发生在运行时，而编译器只看变量的“声明类型”。因为 instanceof 只发生在运行时，而编译器只看变量的“声明类型”。
                yee[j] 的声明类型是 Employee。哪怕你已经判断过它是 Manager，编译器依然只认 Employee 上有的成员。
            所以：
                  yee[j].getDept()          // 编译错：Employee 里没有 getDept()
                  ((Manager) yee[j]).getDept()  // 对：先把静态类型变成 Manager
            括号为什么必须有
                  (Manager) yee[j].getDept()
                  // 编译器理解成：(Manager) (yee[j].getDept())
                  // 先调 getDept() → 还是编译错
                    括号是把“转型”限定在 yee[j] 上的唯一办法，不写就转错了对象。
            不判断直接转会怎样
                      ((Manager) yee[j]).getDept()   // 去掉 if
                      编译能过（Employee 和 Manager 是父子，允许转）
                      一旦 yee[j] 实际是 Worker → 运行时 ClassCastException
                      所以 instanceof 是运行时的校验，(Manager) 是让编译器接受的转换，两件事缺一不可。*/


        }
    }

}
