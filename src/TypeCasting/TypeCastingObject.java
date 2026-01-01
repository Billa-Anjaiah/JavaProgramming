package TypeCasting;

class Parent{
	String name="Billa";
	void m1() {
		System.out.println("This is m1 method from Parent ....");
	}
}

class Child extends Parent{
	int i=100;
	void m2() {
		System.out.println("This is m2 method from Child");
	}
}



public class TypeCastingObject {

	public static void main(String[] args) {
		
	/*	Child c =new Child();
		System.out.println(c.name);
		c.m1();
		System.out.println(c.i);
		c.m2();
	*/	
		
	/*	Parent p =new Child();
		System.out.println(p.name);
		p.m1();
	*/	
		//Parent p1=new Parent();
		//Child c1=(Child)p1;
		Child c2=(Child) new Parent();
		System.out.println(c2.name);
		c2.m1();
		System.out.println(c2.i);
		c2.m2();
		
	
	}

}
