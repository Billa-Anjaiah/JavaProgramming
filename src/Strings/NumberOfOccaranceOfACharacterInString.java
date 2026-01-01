package Strings;

public class NumberOfOccaranceOfACharacterInString {

	public static void main(String[] args) {
		
		String s="selenium java programming automation";
		int totalCount=s.length();
		System.out.println("Total Count:"+totalCount);
		int removeACount=s.replace("m", "").length();
		System.out.println("Count of a occarances:"+(totalCount-removeACount));
	}

}
