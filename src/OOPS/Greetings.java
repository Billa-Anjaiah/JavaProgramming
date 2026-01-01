package OOPS;

public class Greetings {

	//No params    no return type
	void m1() {
		System.out.println("Hello..");
	}

	//No params     return type
	String m2() {
		return ("Hello..How are you?");
	}

	//params     no return type
	void m3(String name) {
		System.out.println("Hello.."+name);
	}

	//params      return type
	String m4(String name) {
		return ("Hello.."+name);
	}
}
