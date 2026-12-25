package com.arrays;

import java.util.Arrays;

public class MinMaxArray {
	public static void main(String[] args) {
		
		int[] arr = {50, 20, 80, 10, 40, 90, 30};
		
		int min=arr[0];
		int max=arr[0];
		
		for(int i=0;i<=arr.length-1;i++) {
			
			if(arr[i]>max) {
				max=arr[i];
			}
			
			if(arr[i]<min) {
				min = arr[i];
			}
		}
		
		System.out.println("Maximum element from array  :: " +max);
		System.out.println("Minimum element from array  :: " +min);
		
		System.out.println("Minimum and maximum Elements using Streams");
        int smallest = Arrays.stream(arr).min().getAsInt();
        int largest = Arrays.stream(arr).max().getAsInt();
        System.out.println("Smallest Element: " + smallest);
        System.out.println("Largest Element: " + largest);
		
	}
	

}
