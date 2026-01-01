package ExceptionHandling;

import java.util.Scanner;

public class HandlingException {

	public static void main(String[] args) {

		System.out.println("Program is started..");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		try {
		System.out.println(100/num);
		}catch(ArithmeticException e) {
			System.out.println("invalid data");
		}
		
		System.out.println("Program is completed...");
		System.out.println("Program is exited...");

	}

}
