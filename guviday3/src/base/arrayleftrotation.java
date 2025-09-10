package base;
import java.util.Arrays;

public class arrayleftrotation {
public static void rotate(int[]arr,int k) {


	int temp;
	int n=arr.length;
	k=k%n;	
	for(int i=0;i<k;i++) {
		temp=arr[0];
		for(int j=0;j<arr.length-1;j++) {
			arr[j]=arr[j+1];
		}
		arr[n-1]=temp;
		
	}}
	
public static void main(String[]args) {
	int[] values = {1,2,3,4,5};
	int k=3;
	System.out.println("Before rotation");
	System.out.println(Arrays.toString(values));
	rotate(values,k);
	System.out.println("after rotation");
	System.out.println(Arrays.toString(values));
	
	
	
}
}

