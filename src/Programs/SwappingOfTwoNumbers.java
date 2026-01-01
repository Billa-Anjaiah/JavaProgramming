package Programs;

public class SwappingOfTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
          int a=5, b=10;
          System.out.println("Before Swapping the a and b values:"+a +" "+b);
          /*Approach -1
          a = a + b;
          b = a - b;
          a= a - b; */
          
          
          //Approach =3 using third variable
          int temp=0;
          temp=a;
          a=b;
          b=temp;

          
          System.out.println("After Swapping the a and b values:"+a +" "+b);
	}

}
