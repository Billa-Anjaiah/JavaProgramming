package OOPS;

public class MethodOverloading {
	int a=10, b=20;
	void sum() {
		System.out.println("No Parameter:"+(a+b));
	}

	void sum(int x,int y) {
		System.out.println("two integer parameters:"+(x+y));
	}

	void sum(int x,double y) {
		System.out.println("int and double parameter:"+(x+y));
	}

	void sum(double x,int y) {
		System.out.println("double and int parameters:"+(x+y));
	}

	void sum(int x,int y, int z) {
		System.out.println("three parameters:"+(x+y+z));
	}
}
