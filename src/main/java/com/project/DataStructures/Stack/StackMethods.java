package com.project.DataStructures.Stack;

import java.util.ArrayDeque;

public class StackMethods {
    public static void main(String[] args) {
        ArrayDeque<Integer> stack = new ArrayDeque<>();

        //last in first out
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        stack.push(5);

        System.out.println(stack);

        System.out.println("Element from the top of the stack: " + stack.peek());
        System.out.println("Removing element from the top: " + stack.pop());
    }
}
