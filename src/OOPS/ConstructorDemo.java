package OOPS;

public class ConstructorDemo {

	int x,y;
	
	ConstructorDemo(){
		x=100;
		y=200;		
	}
	
	ConstructorDemo(int a, int b){
		x=a;
		y=b;		
	}
	
	void sum() {
		System.out.println(x+y);
	}
	
	public static void main(String[] args) {
		ConstructorDemo cd= new ConstructorDemo(); //invoked default constructor
		cd.sum();
		
		ConstructorDemo cd1= new ConstructorDemo(200,300); //invoked parameterized constructor
		cd1.sum();

	}

}
