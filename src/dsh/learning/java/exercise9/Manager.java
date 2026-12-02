package dsh.learning.java.exercise9;

public class Manager extends Employee{
    private double basemoney;
    private double bouns;
    private String Dept;
    public Manager(double basemoney,double bouns,String Dept){
        this.basemoney = basemoney;
        this.bouns = bouns;
        this.Dept = Dept;
    }
    public String getDept(){
        return Dept;
    }

    @Override
    double salary() {
        return basemoney + bouns;
    }
}
