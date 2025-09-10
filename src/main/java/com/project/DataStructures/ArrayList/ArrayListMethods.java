package com.project.DataStructures.ArrayList;

import java.util.*;

public class ArrayListMethods {
    public static void main(String[] args) {
//        //add() and addAll()
//        List<String> europeanCities = new ArrayList<>();
//
//        europeanCities.add("Kyiv");
//        europeanCities.add("Warsaw");
//        europeanCities.add("Amsterdam");
//
//        Set<String> states = new HashSet<>();
//
//        states.add("Alabama");
//        states.add("Alaska");
//        states.add("Arizona");
//
//        List<String> linkedList = new LinkedList<>();
//        linkedList.addAll(states);
//        linkedList.addAll(0, europeanCities);
//
//        System.out.println(linkedList);

//        //delete the first occurrence
//        List<Integer> nums = new ArrayList<>();
//
//        nums.add(596);
//        nums.add(122);
//        nums.add(543);
//        nums.add(904);
//        nums.add(122);
//
//        nums.remove(Integer.valueOf(122));
//        System.out.println(nums);

//        List<String> names = new ArrayList<>();
//        System.out.println("Is the list " + names + " empty? \n" + names.isEmpty());
//
//        names.add("Karina");
//        names.add(0, "Larysa");
//        names.add("Olena");
//
//        System.out.println(names.isEmpty());

//        List<Double> doubleList = Arrays.asList(1.1, 2.2, 3.3, 4.4, 5.5, 8.8);
//        System.out.println(doubleList);
//
//        doubleList.set(5, 6.6);
//        System.out.println(doubleList);

//        //sort and reversed sort
        List<String> languages = new ArrayList<>();
        languages.add("Java");
        languages.add("C");
        languages.add("C++");
        languages.add("Python");
        languages.add("C#");
        languages.add("Swift");
        languages.add("Go");
        languages.add("Kotlin");
//
//        languages.sort(Comparator.naturalOrder());
//        System.out.println(languages);
//
//        languages.sort(Comparator.reverseOrder());
//        System.out.println(languages);

//        String[] langArray = new String[languages.size()];
//        languages.toArray(langArray);

        List<String> languages2 = new ArrayList<>(languages);
        languages2.subList(1, 3).clear();
        System.out.println(languages2);
        languages2.add(2, "C++");
        languages2.add(3, "C");

        languages.replaceAll(e -> e.toUpperCase());
        System.out.println(languages);

        List<Integer> numbers = new ArrayList(Arrays.asList(1, 2, 3, 4, 5));
        numbers.replaceAll(e -> e*e);
        System.out.println(numbers);

//        numbers.removeIf(e -> (e % 2) != 0);
//        System.out.println(numbers);

        numbers.forEach((e) -> {
            e *= 10;
            System.out.println(e);
        });

        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }


    }

}
