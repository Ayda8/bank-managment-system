package org.example.users;

public class Employee extends User {
    private double salary;
    private String position;

    public Employee(String name, int age, String gender, String nationalId,double salary,String position) {
        super(name, age, gender,nationalId);
        this.salary = salary;
        this.position = position;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary ) {
        if (salary > 100)
            this.salary = salary;
        else
            System.out.println("salary must be greater than 100");



    }

    public void increaseSalary(double percent) {
        double increaseAmount = salary * (percent / 100);
        salary += increaseAmount;
        System.out.println(getName() + " got a raise of " + percent + "%, new salary: " + salary);
    }

    @Override
    public void printInfo() {
        System.out.println("Employee: " + getName() + ", Age: " + getAge() + ", Gender: " + getGender() + ", Salary: " + salary);
    }
}
