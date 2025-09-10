package base;

import java.util.Arrays;

public class arraydemp1 {
    public static void main (String[]args) {
    	int[] arr= {1,2,3,4,5};
    	for(int i=0;i<arr.length;i++) {
    		System.out.println(arr[i]);}
    	Arrays.sort(arr);
    	System.out.println("after sorting");
    	for (int i : arr) {
    		System.out.print(i);
    	}
    	}
    }

