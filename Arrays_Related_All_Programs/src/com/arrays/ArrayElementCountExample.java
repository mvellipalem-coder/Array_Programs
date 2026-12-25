package com.arrays;

import java.util.Arrays;
import java.util.HashMap;

public class ArrayElementCountExample {

	static void arrayElementCount(int[] arr) {
		
		HashMap<Integer, Integer> freq= new HashMap<Integer, Integer>();
		
		for(int i=0;i<=arr.length-1;i++) {
			if(freq.containsKey(arr[i])) {
				freq.put(arr[i],freq.get(arr[i])+1);
			}
			else {
				freq.put(arr[i], 1);
			}
		}
		System.out.println("Input Array : "+Arrays.toString(arr));
        
        System.out.println("Element Count : "+freq);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		arrayElementCount(new int[]{4, 5, 4, 5, 4, 6});
        
        System.out.println("-------------------------");
          
        arrayElementCount(new int[]{12, 9, 12, 9, 10, 9, 10, 11});
          
        System.out.println("-------------------------");
          
        arrayElementCount(new int[]{891, 187, 891, 187, 891, 476, 555, 741});
	}

}
