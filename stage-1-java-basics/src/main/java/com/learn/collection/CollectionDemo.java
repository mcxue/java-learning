package com.learn.collection;

import java.util.*;

public class CollectionDemo {

    public static void main(String[] args) {
        System.out.println("=== 集合框架 ===");

        System.out.println("\n--- List (有序列表，可重复) ---");
        List<String> fruits = new ArrayList<>();
        fruits.add("苹果");
        fruits.add("香蕉");
        fruits.add("橙子");
        fruits.add("苹果");
        System.out.println("List 内容: " + fruits);
        System.out.println("第一个元素: " + fruits.get(0));
        System.out.println("元素个数: " + fruits.size());
        System.out.println("是否包含 '香蕉': " + fruits.contains("香蕉"));
        fruits.remove("苹果");
        System.out.println("删除后: " + fruits);

        System.out.println("\n--- Set (无序集合，不可重复) ---");
        Set<String> colors = new HashSet<>();
        colors.add("红色");
        colors.add("蓝色");
        colors.add("绿色");
        colors.add("红色");
        System.out.println("Set 内容: " + colors);
        System.out.println("元素个数: " + colors.size());

        System.out.println("\n--- Map (键值对映射) ---");
        Map<String, Integer> scores = new HashMap<>();
        scores.put("张三", 90);
        scores.put("李四", 85);
        scores.put("王五", 95);
        System.out.println("Map 内容: " + scores);
        System.out.println("张三的分数: " + scores.get("张三"));
        System.out.println("所有键: " + scores.keySet());
        System.out.println("所有值: " + scores.values());

        System.out.println("\n--- 遍历 List ---");
        for (String fruit : fruits) {
            System.out.println("水果: " + fruit);
        }

        System.out.println("\n--- 遍历 Map ---");
        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue() + " 分");
        }
    }
}
