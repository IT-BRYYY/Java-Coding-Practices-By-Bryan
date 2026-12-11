package ExerciseNoAiGuide;

abstract class Employee{
    private String name;

    protected Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculatePay();

}

class FullTime extends Employee {
    private double salary;

    FullTime(String name, double salary){
        super(name);
        this.salary = salary;
    }

    @Override
    public double calculatePay() {
        return salary;
    }
}

class PartTime extends Employee{

    private double rate;
    private int hours;

    PartTime(String name, double rate, int hours){
        super(name);
        this.rate = rate;
        this.hours = hours;
    }

    @Override
    public double calculatePay() {
        return rate * hours;
    }
}

class Intern extends Employee{
    private double allowance;

    Intern(String name, double allowance){
        super(name);
        this.allowance = allowance;
    }

    @Override
    public double calculatePay(){
        return allowance;
    }
}

public class Main {
    public static void main (String []args){
        double total = 0;
        Employee [] staff = {
                new FullTime("Ama", 30000),
                new PartTime("Bentot", 150, 80),
                new Intern("Benandben", 5000)

        };

        for(Employee e : staff) {
            System.out.println(e.getName() + ": " + e.calculatePay());
            total+= e.calculatePay();
        }

        System.out.println("Total: " + total);
    }
}
