package com.project.DataStructures.Deque;

import java.util.ArrayDeque;
import java.util.Iterator;

public class DequeMethods {
    public static void main(String[] args) {
        ArrayDeque<String> colors = new ArrayDeque<>();
        colors.add("Turquoise");
        colors.add("Cyan");
        colors.add("Gray");
        colors.addLast("Purple");

        colors.offerFirst("Salmon");

        //prints true (offer)
        System.out.println("Testing offer method: " + colors.offerLast("Orange"));
        //[Salmon, Turquoise, Cyan, Gray, Purple, Orange]
        System.out.println(colors);

        String temp = colors.peek();
        String temp2 = colors.peekLast();

        System.out.println("The first element: " + temp + ", and the last element: " + temp2);

        System.out.println(colors.remove("Purple"));
        System.out.println(colors);

        System.out.println(colors.poll());
        System.out.println(colors);

        //colors.pollLast();
        Iterator<String> iterator = colors.iterator();

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        System.out.println("");

        Iterator<String> descIterator = colors.descendingIterator();
        while (descIterator.hasNext()) {
            System.out.println(descIterator.next());
        }

        System.out.println("Head element: " + colors.element());
    }
    }

