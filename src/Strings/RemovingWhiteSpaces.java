package Strings;

public class RemovingWhiteSpaces {

	public static void main(String[] args) {
		String s="Selenium     java   programming";
		System.out.println("Before remove white spaces:"+s);
		s=s.replaceAll("\\s", "");
		System.out.println("After remove white spaces:"+s);
	}

}

