package ExceptionHandling;

public class FinallyBlock {

	public static void main(String[] args) {
		
		System.out.println("Program is started..");
		String s="welcome";
		try{
			System.out.println(s.length());
		}/*catch(NullPointerException e) {
			System.out.println("Catch block handled exception..");
			System.out.println(e.getMessage());
		}*/catch(NumberFormatException e) {
			System.out.println("Catch block handled exception..");
			System.out.println(e.getMessage());
		}finally {
			System.out.println("Entered into finally block ");
		}
		
		System.out.println("Program is completed...");
		System.out.println("Program is exited...");
	}

}
