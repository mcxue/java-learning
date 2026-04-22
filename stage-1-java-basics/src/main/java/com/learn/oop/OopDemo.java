package com.learn.oop;

public class OopDemo {

    public static void main(String[] args) {
        System.out.println("=== 面向对象编程 ===");

        System.out.println("\n--- 1. 创建对象 ---");
        Person person = new Person("张三", 30);
        person.introduce();
        person.work();

        System.out.println("\n--- 2. 继承与多态 ---");
        Student student = new Student("李四", 20, "清华大学");
        student.introduce();
        student.work();
        student.study();

        Person person2 = student;
        person2.work();

        System.out.println("\n--- 3. 接口 ---");
        Flyable bird = new Bird("麻雀");
        bird.fly();
        bird.glide();
    }
}
