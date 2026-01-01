package Programs;

public class Increment_DecreementOperators {

	public static void main(String[] args) {
		int a =10;
		int res=a++;
		System.out.println(res);
		System.out.println(a);
		
		int b=10;
		int res1 = ++b;
		System.out.println(res1);
		System.out.println(b);
		
		int c =100;
		c--;
		System.out.println("Post decrement :"+c);
		
		int d =100;
		int res2 =d--;
		System.out.println("Post decrement of res varible:"+res2);
		System.out.println("Post decreement of same veriabl:"+d);
		
		int e=100;
		int res3 =--e;
		System.out.println("Pre decreement of res3 :"+res3);
		System.out.println("Pre decreement of same variable :"+e);
	}
}
