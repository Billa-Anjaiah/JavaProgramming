package Strings;

import java.util.Arrays;

public class StringMutable_StringImmutable {

	public static void main(String[] args) {
		
		/* Mutable - We can change
		 * Immutable -We cannot change
		 */
		
		int a[]= {20,10,40,30,50};
		System.out.println(Arrays.toString(a));
	    Arrays.sort(a);// this is mutable - we can change the original values
	    System.out.println(Arrays.toString(a));
	    
	    //String is immutable - we can changes original string characters
	    String s=new String("welcome");
	    System.out.println(s);
	    String concatString=s.concat("to Java");
	    System.out.println(s);
	    System.out.println(concatString);
	    
		

	}

}
