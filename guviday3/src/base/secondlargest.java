package base;

public class secondlargest {

public static void main (String[] args) {
			int[] numbers= {12,13,15,6,67,55};
			int second_large=Integer.MIN_VALUE;
			int first_large=Integer.MIN_VALUE;
			for (int i=0;i<numbers.length;i++)
				if (numbers[i]>first_large)
				{
				second_large=first_large;
				first_large=numbers[i];
			
				}
				else if(numbers[i]>second_large && numbers[i] !=first_large) { 
					second_large=numbers[i];
				}
         System.out.println("first_large="+first_large);
		System.out.println("second_large="+second_large);
	}
	}


