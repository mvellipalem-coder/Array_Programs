//Write a Java program to find the intersection of two arrays? 

package com.arrays;

public class CommonElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = {10, 20, 30, 40, 50, 80};
        int[] arr2 = {30, 40, 50, 60, 70, 60};

        System.out.println("Common elements:");

        for (int i = 0; i < arr1.length; i++) {

            for (int j = 0; j < arr2.length; j++) {

                if (arr1[i] == arr2[j]) {

                    System.out.print(arr1[i] + " ");
                    break;
                }
            }
        }

	}

}
