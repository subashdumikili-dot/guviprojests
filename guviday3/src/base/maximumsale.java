package base;

public class maximumsale {
	public static void main (String[] args) {
		int[] sale= {120,130,140,150};
		int max_sale=Integer.MIN_VALUE;
		for (int i=0;i<sale.length;i++)
			if (sale[i]>max_sale)
			{
				max_sale=sale[i];
			}

	System.out.println("max sale="+max_sale);
	}}
