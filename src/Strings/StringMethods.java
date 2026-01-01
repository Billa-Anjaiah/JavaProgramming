package Strings;

import java.util.Arrays;

public class StringMethods {

	public static void main(String[] args) {
		String s="abc,123@xyz";
		String arr1[]=s.split(",");
		System.out.println(Arrays.toString(arr1)); //[abc, 123@xyz]
		String arr2[]=arr1[1].split("@"); 
		System.out.println(Arrays.toString(arr2)); //[123, xyz]
		
		System.out.println(arr1[0]); //abc
		System.out.println(arr2[0]); //123
		System.out.println(arr2[1]); //xyz
	}

}
