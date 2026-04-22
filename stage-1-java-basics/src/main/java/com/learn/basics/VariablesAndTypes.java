package com.learn.basics;

public class VariablesAndTypes {

    public static void main(String[] args) {
        System.out.println("=== 变量与数据类型 ===");

        int age = 25;
        double price = 99.99;
        boolean isActive = true;
        char grade = 'A';
        String name = "Alice";

        final int MAX_SIZE = 100;

        System.out.println("姓名: " + name);
        System.out.println("年龄: " + age);
        System.out.println("价格: " + price);
        System.out.println("是否激活: " + isActive);
        System.out.println("等级: " + grade);
        System.out.println("最大尺寸: " + MAX_SIZE);

        System.out.println("\n=== 类型转换 ===");
        int intValue = 100;
        long longValue = intValue;
        double doubleValue = intValue;
        System.out.println("int -> long: " + longValue);
        System.out.println("int -> double: " + doubleValue);

        double pi = 3.14159;
        int intPi = (int) pi;
        System.out.println("double -> int (强制转换): " + intPi);

        System.out.println("\n=== 字符串操作 ===");
        String firstName = "Zhang";
        String lastName = "San";
        String fullName = firstName + " " + lastName;
        System.out.println("全名: " + fullName);
        System.out.println("长度: " + fullName.length());
        System.out.println("转大写: " + fullName.toUpperCase());
        System.out.println("是否包含 'San': " + fullName.contains("San"));
    }
}
