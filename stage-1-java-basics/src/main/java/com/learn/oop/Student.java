package com.learn.oop;

public class Student extends Person {

    private String school;

    public Student(String name, int age, String school) {
        super(name, age);
        this.school = school;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    @Override
    public void work() {
        System.out.println(getName() + " 正在 " + school + " 学习...");
    }

    public void study() {
        System.out.println(getName() + " 在做作业");
    }
}
