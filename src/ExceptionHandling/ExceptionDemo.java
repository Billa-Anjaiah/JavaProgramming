package ExceptionHandling;

import java.util.Scanner;

public class ExceptionDemo {

	public static void main(String[] args) {
	System.out.println("Program is started..");
	Scanner sc=new Scanner(System.in);
	
	//Example 1
	/*System.out.println("Enter a Number:");
	int num=sc.nextInt();
	System.out.println(100/num); // ArithmeticException
	*/
	
	//Example2
	/*int a[]=new int[5];
	System.out.println("Enter the position(0-4):");
	int position=sc.nextInt();
	System.out.println("Enter a value:");
	int value=sc.nextInt();
	a[position]=value;  //ArrayIndexOutOfBoundsException
	System.out.println(a[position]);
	*/
	
	//Example3
	/*System.out.println("Enter String value:");
	String s=sc.next();
	int num=Integer.parseInt(s);//NumberFormatException
	System.out.println(s);
	*/
	
	//Example 4 
	String s=null;
	System.out.println(s.length());//NullPointerException
	
	
	System.out.println("Program is completed...");
	System.out.println("Program is exited...");

	}

}
