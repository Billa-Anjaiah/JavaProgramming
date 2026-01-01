package ExceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class CheckedExceptions {

	public static void main(String[] args) throws FileNotFoundException {

		System.out.println("Program is started..");
		System.out.println("Program is inprogress..");

		FileInputStream file =new FileInputStream("C:\\Text.txt");
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Program is completed...");
		System.out.println("Program is exited...");
	}

}
