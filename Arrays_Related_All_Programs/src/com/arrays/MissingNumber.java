package com.arrays;

public class MissingNumber {
	
public static void main(String[] args) {
	
	
	int[] arr= {1,2,3,4,6,7,8,9};
	
	int maxNum=9;
	int expectedSum = maxNum * (maxNum + 1) / 2;
	System.out.println("Expected Sum : " +expectedSum);
	
	int actualSum = 0;
	for(int i=0;i<=arr.length-1;i++) {
		actualSum=actualSum+arr[i];
	}
	System.out.println("Actual Sum : " +actualSum);
	
	int missingNumber = expectedSum-actualSum;
	
	System.out.println("Missing Number from array : " +missingNumber);
	
}

}
