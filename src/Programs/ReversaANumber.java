package Programs;

import java.util.Scanner;

public class ReversaANumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a Number:");
		int number=sc.nextInt();
		
		int rev=0;
		while(number!=0){
			rev= rev*10 + number%10;
			number=number/10;
		}
		System.out.println("The reverse number :"+rev);

	}

}
