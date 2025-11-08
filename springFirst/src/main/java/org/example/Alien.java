package org.example;

public class Alien {
    private  int age;
    private Laptop  lap; ;
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    Alien(int age , int salary, Laptop lap){
        this.age = age;
        this.salary = salary;
        this.lap = lap;
    }
    public int getAge() {
        return age;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }

    public void setAge(int age) {
        System.out.println("setter is called...");
        this.age = age;
    }

    public  void code(){
        System.out.println("coding...");
        lap.compile();
    }

}
