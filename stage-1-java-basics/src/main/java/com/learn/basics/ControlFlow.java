package com.learn.basics;

public class ControlFlow {

    public static void main(String[] args) {
        System.out.println("=== 控制流 ===");

        System.out.println("\n--- if-else ---");
        int score = 85;
        if (score >= 90) {
            System.out.println("优秀");
        } else if (score >= 80) {
            System.out.println("良好");
        } else if (score >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }

        System.out.println("\n--- switch ---");
        String day = "Monday";
        switch (day) {
            case "Monday":
            case "Tuesday":
            case "Wednesday":
            case "Thursday":
            case "Friday":
                System.out.println("工作日");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("周末");
                break;
            default:
                System.out.println("无效的日期");
        }

        System.out.println("\n--- for 循环 ---");
        for (int i = 1; i <= 5; i++) {
            System.out.println("第 " + i + " 次");
        }

        System.out.println("\n--- while 循环 ---");
        int count = 3;
        while (count > 0) {
            System.out.println("倒计时: " + count);
            count--;
        }

        System.out.println("\n--- do-while 循环 ---");
        int num = 0;
        do {
            System.out.println("num = " + num);
            num++;
        } while (num < 3);
    }
}
