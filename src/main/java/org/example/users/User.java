package org.example.users;

import org.example.managment.Printable;

public class User implements Printable {
    private String name;
    private int age;
    private String gender;
    private String nationalId;

    public User(String name, int age, String gender,String nationalId) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.nationalId = nationalId;
    }

    public String getNationalId() {
        return nationalId;
    }

    public void setNationalId(String nationalId) {
        if (nationalId !=null && nationalId.matches("\\d{10}"))
        this.nationalId = nationalId;
        else
            System.out.println("national ID must be a 10-digit number.");
    }


    public String getName() { return name; }
    public void setName(String name) {
        if (name!=null && !name.isEmpty())
            this.name = name;
        else
            System.out.println("name can not be empty");

    }
    public int getAge() { return age; }
    public void setAge(int age) {
        if (age > 0 && age <120 )
            this.age = age;
        else
            System.out.println("age is not valid");
    }

    public String getGender() { return gender; }


    public void setGender(String gender) {
        if (gender != null && (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female"))) {
            this.gender = gender;
        } else {
            System.out.println("gender must be male or female");
        }



    }
    @Override
    public void printInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Gender: " + gender);
    }
}
