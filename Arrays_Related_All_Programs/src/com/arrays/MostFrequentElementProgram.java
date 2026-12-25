package com.arrays;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class MostFrequentElementProgram {
	
	static void getMostFrequentElement(int[] arr) {
		
		HashMap<Integer, Integer> map= new HashMap<Integer, Integer>();
		
		for(int num:arr) {
			if(map.containsKey(num))
			{
				map.put(num, map.get(num)+1);
			}
			else {
				map.put(num, 1);
			}		
		}
		
		int element=arr[0];
		int freq=0;
		
		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if(entry.getValue()>freq) {
				element=entry.getKey();
				freq=entry.getValue();
			}
		}
		
		if(freq > 1)
        {
            System.out.println("Input Array : "+Arrays.toString(arr));            
            System.out.println("The most frequent element : "+element);            
            System.out.println("Its frequency : "+freq);            
            System.out.println("========================");
        }
        else
        {
            System.out.println("Input Array : "+Arrays.toString(arr));            
            System.out.println("No frequent element. All elements are unique.");            
            System.out.println("=========================");
        }
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		getMostFrequentElement(new int[]{4, 5, 8, 7, 4, 7, 6,7});        
        getMostFrequentElement(new int[]{1, 2, 7, 5, 3, 6});
	}

}
