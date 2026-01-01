package OOPS;

class A{
	int a=10;
	void display() {
		System.out.println("A Class dispaly method:"+a);
	}
}

class B extends A{
	int b=20;
	void print() {
		System.out.println("B Class print method:"+b);
	}
}

class C extends B{
	int c=100;
	void show() {
		System.out.println("C Class show method:"+c);
	}
}




public class InheritanceTypes {

	public static void main(String[] args) {
		
		C cobj = new C();
		System.out.println(cobj.a);
		System.out.println(cobj.b);
		System.out.println(cobj.c);
		cobj.display();
		cobj.print();
		cobj.show();
	}

}
