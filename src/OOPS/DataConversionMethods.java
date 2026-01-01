package OOPS;

public class DataConversionMethods {

	public static void main(String[] args) {

      //Convert all string data into primitive data :int, double,float ,short ,long ,char and boolean
		String s1="123";
		String s2="100";
		String s3="welocome";
        String s4="true";		
		
		System.out.println(Byte.parseByte(s1)+Byte.parseByte(s2));
		System.out.println(Short.parseShort(s1)+Short.parseShort(s2));
		System.out.println(Integer.parseInt(s1)+Integer.parseInt(s2));
		System.out.println(Long.parseLong(s1)+Long.parseLong(s2));
		System.out.println(Double.parseDouble(s1)+Double.parseDouble(s2));
		System.out.println(Float.parseFloat(s1)+Float.parseFloat(s2));
		System.out.println(Boolean.parseBoolean(s3));// false-other than true, it will return false
		System.out.println(Boolean.parseBoolean(s4));//true
		
		//convert Primitive data type: int, float, bool, char --> String
		int a=10;
		double d=10.5;
		char grade ='A';
		boolean bool =true;
		System.out.println(String.valueOf(bool));
		System.out.println(String.valueOf(grade));
		System.out.println(String.valueOf(d));
		System.out.println(String.valueOf(a));
		
		

	}

}
