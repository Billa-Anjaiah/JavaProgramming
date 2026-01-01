package OOPS;


class Bank{
	double roi() {
		return 0;
	}
}

class ICICI extends Bank{
	double roi() {
		return 10.5;
	}
}

class SBI extends Bank {
	double roi() {
		return 11.5;
	}
}

public class OverridingDemo {

	public static void main(String[] args) {
		
		Bank b = new Bank();
		System.out.println("Bank roi:"+b.roi());
		
		ICICI i = new ICICI();
		System.out.println("ICICI Bank roi:"+i.roi());
		
		SBI s= new SBI();
		System.out.println("SBI Bank roi:"+s.roi());

	}

}
