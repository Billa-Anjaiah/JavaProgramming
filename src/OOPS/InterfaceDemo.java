package OOPS;

interface Shape{
	int height=10,width=15;
	void circle();

	default void rectangle() {
		System.out.println("Default method: rectangle");
	}

	static void square() {
		System.out.println("Static method: square");
	}
}



public class InterfaceDemo implements Shape{

	int x=100, y=200;
	public void circle() {
		System.out.println("Child class circle method");
	}
	
	void display() {
		System.out.println("Child class display method");
	}
	
	public static void main(String[] args) {

		InterfaceDemo iobj =new InterfaceDemo();
		iobj.circle(); //abstract method
		iobj.rectangle();//default method
		Shape.square(); // static method
		System.out.println(iobj.x);
		System.out.println(iobj.y);
		System.out.println(iobj.height);
		System.out.println(iobj.width);
		
		
		
		Shape s = new InterfaceDemo();  //Only interface methods can be called
		s.circle();
		s.rectangle();
		Shape.square();
		System.out.println(s.height);
		System.out.println(s.width);

		
	}

}
