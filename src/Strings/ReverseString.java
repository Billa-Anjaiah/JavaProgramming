package Strings;

public class ReverseString {

	public static void main(String[] args) {
		//Approach 1- length() and charAt()
		String str="Welcome";
		String revStr="";
		for(int i=str.length()-1;i>=0;i--) {
			revStr+=str.charAt(i);
		}
		System.out.println("Approach1-Reverse string is :"+revStr);
		
		//Approach 2 -Without using charAt() method
		
		String s="Welcome";
		String rev="";
		char c[]=s.toCharArray();
		for(int i=c.length-1;i>=0;i--) {
			rev+=c[i];	
		}
		System.out.println("Approch2-The Reverse string:"+rev);
		
		//Approach 3 -StringBuffer class
		StringBuffer sb = new StringBuffer("Welcome");
		System.out.println("Approach3-Reverse String:"+sb.reverse());
		
		//Approach4 -StringBuilder class
		StringBuilder sb1= new StringBuilder("Welcome");
		System.out.println("Approach4-Reverse String:"+sb1.reverse());

	}

}
