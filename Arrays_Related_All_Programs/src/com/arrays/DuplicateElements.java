//Write a Java program to find duplicate elements in an array? 


package com.arrays;

public class DuplicateElements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {10, 20, 30, 10, 40, 20, 50};

        System.out.println("Duplicate elements:");
        
        for(int i=0;i<=arr.length-1;i++) {
        	for(int j=i+1;j<=arr.length-1;j++) {
        		if(arr[i]==arr[j]) {
        			System.out.print(arr[i] + " ");
        			break;
        		}
        	}
        }
	}

}
