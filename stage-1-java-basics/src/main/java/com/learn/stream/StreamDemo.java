package com.learn.stream;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {

    public static void main(String[] args) {
        System.out.println("=== Stream & Lambda ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        System.out.println("\n--- 原始列表 ---");
        System.out.println(numbers);

        System.out.println("\n--- 1. filter (过滤，保留偶数 ---");
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList());
        System.out.println(evenNumbers);

        System.out.println("\n--- 2. map (转换，乘以 2) ---");
        List<Integer> doubledNumbers = numbers.stream()
                .map(n -> n * 2)
                .collect(Collectors.toList());
        System.out.println(doubledNumbers);

        System.out.println("\n--- 3. sorted (排序) ---");
        List<Integer> sortedNumbers = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(sortedNumbers);

        System.out.println("\n--- 4. reduce (求和) ---");
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        System.out.println("总和: " + sum);

        System.out.println("\n--- 5. 组合操作链 ---");
        int result = numbers.stream()
                .filter(n -> n > 5)
                .map(n -> n * 2)
                .reduce(0, Integer::sum);
        System.out.println("大于 5 的数乘以 2 后求和: " + result);

        System.out.println("\n--- 6. 遍历 ---");
        List<String> names = Arrays.asList("alice", "bob", "charlie");
        names.stream()
                .map(String::toUpperCase)
                .forEach(name -> System.out.println("名字: " + name));
    }
}
