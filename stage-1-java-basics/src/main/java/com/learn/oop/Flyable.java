package com.learn.oop;

public interface Flyable {

    void fly();

    default void glide() {
        System.out.println("正在滑翔...");
    }
}
