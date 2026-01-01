package OOPS;

class Parent{
	int x;
	void display() {
		System.out.println("Parent class display method:"+x);  
	}
}

class Child1 extends Parent{
	int y;
	void print() {
		System.out.println("Child1 class print method:"+y);
	}
}

class Child2 extends Parent{
	int z;
	void show() {
		System.out.println("Child2 classs show method:"+z);
	}
}

public class HierarchyInheritance {

	public static void main(String[] args) {
		
		Child1 ch1 =new Child1();
		System.out.println(ch1.x=100);
		System.out.println(ch1.y=200);
		ch1.display();
		ch1.print();
		
		
		Child2 ch2 =new Child2();
		System.out.println(ch2.x=300);
		System.out.println(ch2.z=400);
		ch2.display();
		ch2.show();
		

	}

}
