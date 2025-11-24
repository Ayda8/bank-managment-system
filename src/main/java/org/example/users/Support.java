package org.example.users;

public class Support extends User {
    private String department;

    public Support(String name, int age, String gender,String nationallId, String department) {
        super(name, age, gender,nationallId);
        this.department = department;
    }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public void helpCustomer(String customerName) {
        System.out.println("support " + getName() + " helped customer " + customerName + " from " + department + " department.");
    }

    @Override
    public void printInfo() {
        System.out.println("support: " + getName() + ", age: " + getAge() + ", gender: " + getGender() + ", department: " + department);
    }
}
