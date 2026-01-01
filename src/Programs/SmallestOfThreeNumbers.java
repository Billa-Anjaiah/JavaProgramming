package Programs;

public class SmallestOfThreeNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		 int a=50, b=40, c=30;
		 if((a<b) && (a<c)){
			 System.out.println("a is smallest number:"+a);
		 }else if((b<c) && (b<a)) {
			 System.out.println("b is smallest number:"+b);
		 }else {
			 System.out.println("c is smallest number:"+c);
		 }
	}

}
