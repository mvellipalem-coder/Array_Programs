//Write a Java program to check the equality of two arrays? 

package com.arrays;

import java.util.Arrays;

public class EqualityOfTwoArrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr1 = {2, 5, 1, 7, 4};  
		int[] arr2 = {2, 5, 1, 7, 4};
//        int[] arr2 = {2, 5, 1, 7, 7};
        boolean isEqual = true;
        
        if(arr1.length == arr2.length) {
        	for(int i=0;i<=arr1.length-1;i++) {
        			if(arr1[i]!=arr2[i]) {
        				isEqual=false;
        			}
        	}
        }
        else {
        	System.out.println(" Both arrays are differnet sizes");
        	isEqual=false;
        }
        
        if(isEqual) {
        	System.out.println("Both arrays are Equal");
        }
        else {
        	System.out.println("Both arrays are not equal");
        }
        
        
        System.out.println(Arrays.equals(arr1, arr2)); 
	}

}
