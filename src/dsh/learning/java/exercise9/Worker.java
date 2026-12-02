package dsh.learning.java.exercise9;

public class Worker extends Employee{
    private double hourlyRate;
    private double workHours;
    public Worker(double hourlyRate,double workHours){
        this.hourlyRate = hourlyRate;
        this.workHours = workHours;
    }

    @Override
    double salary() {
        return hourlyRate * workHours;
    }
}
