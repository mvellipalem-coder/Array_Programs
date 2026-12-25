//Write a Java program to find second largest element in an array of integers?
package com.arrays;

public class SecondLargest {
	
	static int secondLargestEle(int[] arr) {
		int firstLargest,secondLargest;
		
		if(arr[0]>arr[1]) {
			firstLargest = arr[0];
			secondLargest=arr[1];
		}
		else {
			firstLargest = arr[1];
			secondLargest=arr[0];
		}
		for(int i=2;i<=arr.length-1;i++) {
			if(arr[i]>firstLargest) {
				secondLargest=firstLargest;
				firstLargest=arr[i];
			}
			else if(arr[i]<firstLargest && arr[i]>secondLargest){
				secondLargest=arr[i];
			}
		}
		
		return secondLargest;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println(secondLargestEle(new int[] {45, 51, 28, 75, 49, 42}));
		  
        System.out.println(secondLargestEle(new int[] {985, 521, 975, 831, 479, 861}));
  
        System.out.println(secondLargestEle(new int[] {9459, 9575, 5692, 1305, 1942, 9012}));
  
        System.out.println(secondLargestEle(new int[] {47498, 14526, 74562, 42681, 75283, 45796}));
 
	}

}
