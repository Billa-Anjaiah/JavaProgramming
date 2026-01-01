package AccessModifiers;

public class Test1 {

	/*private int x=10; // within the class
	private void display() {
		System.out.println("This is display method of Test1 Class");
	}
	
	public static void main(String[] args) {

		Test1 t =new Test1();
		System.out.println(t.x);
		t.display();
	} */
	
	//default- we can access within the package
	/*	int x=10;
	void display() {
		System.out.println("This is display method of Test1 Class");
	} */
	
	//we can access outside package through inheritance
	/*protected int x=10; 
	protected void display() {
		System.out.println("This is display method of Test1 Class");
	} */
	
	//we can access anywhere in the project through object
	public int x=10; 
	public void display() {
		System.out.println("This is display method of Test1 Class");
	}
	
}
