package com.project.Algorithms.Sorting;

import java.util.Arrays;

public class SelectionSort {

    public static void selectionSort(int[] arr) {
        System.out.println("Initial array: " + Arrays.toString(arr));

        for (int i = 0; i < arr.length - 1; i++) {
            int minIndex = i; //first unsorted is minimal
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
            System.out.println(Arrays.toString(arr));

            //the first element is sorted after 1 iter
        }
    }

    public static void main(String[] args) {
        int[] arr = { 30, 2, 16, 1, 18, 4 };

        selectionSort(arr);
    }
}
