package ConditionalStatements;

public class TernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=200,b=100;
		int x= (a>b) ? a: b;
		System.out.println(x);
		
		int y= (a<b)? a:b;
		System.out.println(y);
		
		int z = (1==1)? 100 : 200;
		System.out.println(z);
		
		int r = (1==2)?100: 200;
		System.out.println(r);
		
		int person_age =15;
		String res= (person_age>=18)? "Eligible": "Not Eligible";
		System.out.println(res);
		
	}

}
