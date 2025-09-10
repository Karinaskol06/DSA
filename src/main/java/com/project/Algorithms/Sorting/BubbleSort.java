package com.project.Algorithms.Sorting;

import java.util.Arrays;

public class BubbleSort {

    public static void bubbleSort(int[] arrayToSort) {
        for (int i = 0; i < arrayToSort.length - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < arrayToSort.length - i - 1; j++) {
                //-i because i elements are already at the right position
                //-1 because we compare with [j + 1]
                if (arrayToSort[j] > arrayToSort[j + 1]) {
                    int temp = arrayToSort[j];
                    arrayToSort[j] = arrayToSort[j + 1];
                    arrayToSort[j + 1] = temp;

                    //if no swaps was detected
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arrayToSort = {1, -3, 4, 6, 7};
        BubbleSort.bubbleSort(arrayToSort);
        System.out.println(Arrays.toString(arrayToSort));
    }
}
