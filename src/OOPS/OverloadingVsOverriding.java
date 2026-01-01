package OOPS;

class ABC{
	void m1(int a) {
		System.out.println("ABC Class:"+a);
	}
	
	void m2(int x) {
		System.out.println("ABC M2 method:"+x);
	}
}

class XYZ extends ABC{
	void m1(int a) {
		System.out.println("XYZ Class:"+a*a);
	}
	
	void m2(int x, int y) {
		System.out.println("XYZ Class m2 method:"+(x+y));
	}
}

public class OverloadingVsOverriding {

	public static void main(String[] args) {
		
       XYZ obj= new XYZ();
       obj.m1(10);
       obj.m2(100);
       obj.m2(10, 20);
	}

}
