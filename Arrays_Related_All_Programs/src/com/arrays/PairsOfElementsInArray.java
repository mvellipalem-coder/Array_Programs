//Write a  Java program to find all pairs of elements in an integer array whose sum is equal to a given number?

package com.arrays;

import java.util.Arrays;

public class PairsOfElementsInArray {
	
	static void findThePairs(int[] arr,int inputNum) {
		
		Arrays.sort(arr);
		System.out.println();
        System.out.println("Pairs of elements whose sum is "+inputNum+" are : ");
        
		int i=0;
		int j=arr.length-1;
		
		while(i<j) {
			if(arr[i]+arr[j]==inputNum) {
				System.out.println(arr[i]+" + " +arr[j]+ " = "+inputNum);
				i++;
				j--;
			}
			else if(arr[i]+arr[j] > inputNum) {
				j--;
			}
			else if(arr[i]+arr[j] < inputNum) {
				i++;
			}
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		findThePairs(new int[] {4, 6, 5, -10, 8, 5, 20}, 10);
		  
        findThePairs(new int[] {4, -5, 9, 11, 25, 13, 12, 8}, 20);
  
        findThePairs(new int[] {12, 13, 10, 15, 8, 40, -15}, 25);
  
        findThePairs(new int[] {12, 23, 10, 41, 15, 38, 27}, 50);
	}

}
