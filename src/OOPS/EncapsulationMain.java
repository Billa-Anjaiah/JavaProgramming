package OOPS;

public class EncapsulationMain {

	public static void main(String[] args) {
		
		EncapsulationDemo en= new EncapsulationDemo();
		en.setAccnum(12345);
		en.setAccname("Sbi");
		en.setBalamount(10000);
		System.out.println(en.getAccnum());
		System.out.println(en.getAccname());
		System.out.println(en.getBalamount());

	}

}
