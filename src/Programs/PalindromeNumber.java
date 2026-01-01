package Programs;

import java.util.Scanner;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a Number:");
		int num=sc.nextInt();
		
		int rev=0;
		int originalNum=num;
		while(num>0) {
			rev=rev*10 + num%10;
			num=num/10;
		}
		if(originalNum == rev) {
			System.out.println("Palindrome number");
		}else {
			System.out.println("Not Palindrome Number");
		}

	}
	
	//16461 is palindrome Number

}
