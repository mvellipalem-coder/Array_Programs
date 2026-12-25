package com.arrays;

import java.util.Arrays;

public class ReverseArray {
	
	public static void main(String[] args) {
		
		int[] arr = {1,2,3,4,5,6,7,8,9};
		System.out.println("Original Array : " +Arrays.toString(arr));
		
		System.out.println("Reversed Array:");
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i] + " ");
		}
		
		System.out.println("");
		System.out.println("Reversed Array Using Swapping Method");
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        
        
        System.out.println("");
		System.out.println("Reversed Array Using Extra empty List");
        int[] rev = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            rev[i] = arr[arr.length - 1 - i];
        }
        for (int i = 0; i < rev.length; i++) {
            System.out.print(rev[i] + " ");
        }
    }

	

}