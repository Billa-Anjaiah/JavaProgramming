package ExceptionHandling;

import java.util.Scanner;

public class MultipleCatchBlocks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Program is started..");
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		try {
		System.out.println(100/num);
		}/*catch(ArithmeticException e){
			System.out.println("Exceptions handled");
			System.out.println(e.getMessage());
		}catch(NullPointerException e){
			System.out.println("Exceptions handled");
			System.out.println(e.getMessage());
		}catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Exceptions handled");
			System.out.println(e.getMessage());
		}catch(NumberFormatException e){
			System.out.println("Exceptions handled");
			System.out.println(e.getMessage());
		}*/
		catch(Exception e){
			System.out.println("Exceptions handled");
			System.out.println(e.getMessage());
		}
		
		
		System.out.println("Program is completed...");
		System.out.println("Program is exited...");
	}

}
