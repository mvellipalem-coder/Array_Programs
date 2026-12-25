
//Move all zeros to the end of the array

package com.arrays;

import java.util.*;
public class MoveAllZerosToEnd {
	public static void main(String[] args) {
		
		int[] arr= {10,0,20,0,30,40,50,0,0,60,90,0};
		int size=arr.length;
		int index=0;
		System.out.println("Original array :: " +Arrays.toString(arr));
		
		for(int i=0;i<=size-1;i++) {
			if(arr[i]!=0) {
				arr[index]=arr[i];
				index++;
			}
		}
		
		while(index<size) {
			arr[index]=0;
			index++;
		}
		System.out.println("");
		System.out.println("After moving all Zeors to End :: " +Arrays.toString(arr));
		
	}

}
