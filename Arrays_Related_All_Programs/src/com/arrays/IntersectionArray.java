package com.arrays;

import java.util.Arrays;
import java.util.HashSet;

public class IntersectionArray {

    static void intersection(int[] ... inputArrays) {

        HashSet<Integer> intersectionSet = new HashSet<Integer>();

        System.out.println("Input Arrays :");
        System.out.println("======================");

        // Print all input arrays
        for (int[] inputArray : inputArrays) {
            System.out.println(Arrays.toString(inputArray));
        }

        // Add elements of the first array
        for (int num : inputArrays[0]) {
            intersectionSet.add(num);
        }

        // Find common elements in remaining arrays
        for (int i = 1; i < inputArrays.length; i++) {

            HashSet<Integer> currentSet = new HashSet<Integer>();

            for (int num : inputArrays[i]) {
                currentSet.add(num);
            }

            intersectionSet.retainAll(currentSet);
        }

        System.out.println("======================");
        System.out.println("Intersection Of All Input Arrays :");
        System.out.println("======================");

        System.out.println(intersectionSet);
    }

    public static void main(String[] args) {

        int[] inputArray1 = {2, 3, 4, 7, 1};

        int[] inputArray2 = {4, 1, 3, 5};

        int[] inputArray3 = {8, 4, 6, 2, 1};

        int[] inputArray4 = {7, 9, 4, 1};

        intersection(inputArray1, inputArray2,
                     inputArray3, inputArray4);
    }
}

