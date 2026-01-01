package OOPS;

public class GreetingsMain {

	public static void main(String[] args) {
		
		Greetings gr1=new Greetings();
		gr1.m1();
		String msg=gr1.m2();
		System.out.println(msg);
		gr1.m3("Billa");
		String msg2 =gr1.m4("Sujeeth");
		System.out.println(msg2);

	}

}
