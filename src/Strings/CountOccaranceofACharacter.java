package Strings;

public class CountOccaranceofACharacter {

	public static void main(String[] args) {
		
		String s="abcabcabcaabbccccbbaaaa";
		char a_dublicate='a';
		char b_dublicate='b';
		char c_dublicate='c';
		int a_count=0;
		int b_count=0;
		int c_count=0;
		
		char c[]=s.toCharArray();
		for(int i=0;i<c.length;i++) {
			if(c[i] ==a_dublicate) {
				a_count++;
			}
			if(c[i] ==b_dublicate) {
				b_count++;
			}
			if(c[i] ==c_dublicate) {
				c_count++;
			}
		}
		System.out.println("a number of occurance:"+a_count);
		System.out.println("b number of occurance:"+b_count);
		System.out.println("c number of occurance:"+c_count);


	}

}
