package OOPS;

abstract class AbstractClass1{
	 void m1() {
		 System.out.println("Abstract Class m1 method");
	 }
	 
	 abstract void m2();
}
public class AbstractClass extends AbstractClass1 {

	public static void main(String[] args) {
		
		AbstractClass ac=new AbstractClass();
		ac.m1();
		ac.m2();

	}



	void m2() {
		
		System.out.println("implemented in the child class");
		
	}

}
