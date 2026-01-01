package Arrays;

import java.util.Scanner;

public class TakingInputFromKeyboard {

	public static void main(String[] args) {
     
		Scanner sc =new Scanner(System.in);
		System.out.print("Enter a Number:");
		int int_number=sc.nextInt();
		System.out.println("Your Entered Integer Number is:"+int_number);
		
		
		System.out.print("Enter a Decimal Number:");
		double decimal_number=sc.nextDouble();
		System.out.println("Your Entered Double Number is:"+decimal_number);
		
		System.out.print("Enter a Your Name:");
		String name=sc.next();
		System.out.println("Your Entered Name is:"+name);
		
		System.out.print("Enter a unknown value:");
		Object value=sc.next();
		System.out.println("Your Entered Value is:"+value);

	}

}
