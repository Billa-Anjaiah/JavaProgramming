package Strings;

public class CountEachWordInString {

	public static void main(String[] args) {
		
		String s="Welcome to java";
		String splitStr[]=s.split(" ");
		System.out.println(splitStr.length);
		int count =0;
		for(int i=0;i<splitStr.length;i++) {
			count++;
		}
		
		System.out.println("Total words count in string is :"+count);
	}

}
