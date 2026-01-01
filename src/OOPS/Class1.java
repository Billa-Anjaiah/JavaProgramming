package OOPS;

public class Class1 extends Class2 implements Interface1,Interface2{
	
	public void m1() {
		System.out.println("interface1 m1 method implemented in child class:"+x);
	}
	
	public void m2() {
		System.out.println("interface2 m2 method impletemented in child calss:"+y);
	}

	public static void main(String[] args) {
		
		Class1 c1 =new Class1();
		c1.m1();
		c1.m2();
		c1.m3();

	}

}
