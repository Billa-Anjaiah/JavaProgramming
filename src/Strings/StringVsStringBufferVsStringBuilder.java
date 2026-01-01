package Strings;

public class StringVsStringBufferVsStringBuilder {

	public static void main(String[] args) {
	
		String s="welcome";
		s.concat("to java");
		System.out.println("After concat in String:"+s); // immutable -it cannot change:welcome
		
		StringBuffer sb= new StringBuffer("welcome");
		sb.append("to java");
		System.out.println("After append in StringBuffer:"+sb);//mutable:it can change:welcometo java
		
		StringBuilder sb1= new StringBuilder("welcome");
		sb1.append("to java");
		System.out.println("After append in StringBuilder:"+sb1);//mutable:it can change:welcometo java  
		

	}

}
