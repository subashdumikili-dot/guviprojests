package base;
public class marknormalizer {
public static void main (String[] args) {
	 int[] marks= {95,96,100,88};
	 for (int i=0;i<marks.length;i++) {
		 marks[i]=Math.max(90,marks[i]+5);
	 }
	 System.out.println("After adddinng 5 /n");
	 for(int i: marks) {
		System.out.println(i);
		
	 }
}
}