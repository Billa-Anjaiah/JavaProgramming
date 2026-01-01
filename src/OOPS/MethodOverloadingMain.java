package OOPS;

public class MethodOverloadingMain {

	public static void main(String[] args) {
	
		MethodOverloading mol=new MethodOverloading();
		mol.sum(); //No Parameter:30
		mol.sum(10, 40);//two integer parameters:50
		mol.sum(10, 10.5);//int and double parameter:20.5
		mol.sum(10.5, 20);//double and int parameters:30.5
		mol.sum(10, 20, 30);//three parameters:60

	}

}
