package Strings;

public class RemoveJunk_SpacialCharacters {

	public static void main(String[] args) {
		String s="Java@#$%^&^&^%Programming Selenium Java #$%%^&^&&*%&";
		System.out.println("Before removing Junk:"+s);
		s=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println("After removing Junk:"+s);
	}

}
