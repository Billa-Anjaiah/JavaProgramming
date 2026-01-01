package OOPS;

public class StaticKeywordDemo {

	static int a=10;
	int b=20;
	
	static void m1() {
		System.out.println("Static method:"+a);
	}
	
	void m2() {
		System.out.println("non static method:"+b);
	}
	
	void m(){
	    System.out.println(a);
	    System.out.println(b);
	    m1();
	    m2();
	}
	
	
	
/*	public static void main(String[] args) {

      System.out.println(a);
      m1();
      
      StaticKeywordDemo s =new StaticKeywordDemo();
      s.m2();
      s.m();
      

	} */

}
