package com.arrays;

import java.util.Arrays;

public class minimumAbsoluteDifference {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = {6, 2, 8, 10, 15, 4};
		
		Arrays.sort(arr);
		
        int minDifference = Integer.MAX_VALUE;

        for (int i = 0; i < arr.length - 1; i++) {

            int difference = Math.abs(arr[i] - arr[i + 1]);

            if (difference < minDifference) {
                minDifference = difference;
            }
        }

        System.out.println("Minimum Absolute Difference: "
                           + minDifference);
	}

}
