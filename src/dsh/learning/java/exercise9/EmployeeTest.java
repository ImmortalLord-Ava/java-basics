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
            }//解答；
        }
    }

}
