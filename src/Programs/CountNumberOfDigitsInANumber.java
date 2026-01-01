package Programs;

import java.util.Scanner;

public class CountNumberOfDigitsInANumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number:");
		int num=sc.nextInt();
		int count=0;
		while(num>0) {
			num=num/10;
			count++;
		}
		System.out.println("The count of digits in a number :"+count);
		

	}

}
