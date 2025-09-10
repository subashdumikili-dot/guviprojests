package base;

public class overloadingdemo {
         void display() {
        	System.out.println("Hello");}
        	
         void display(String name){
        	System.out.println("hello"+name);}
         void display(int a,int b) {
        	 System.out.println("product="+a*b);}
         public static void main (String[] args) {
        	 overloadingdemo obj=new overloadingdemo();
        			 obj.display();
        	         obj.display("JEO");
        	         obj.display(2,2);
        			 
        	 
        	 }
         }
     
      

