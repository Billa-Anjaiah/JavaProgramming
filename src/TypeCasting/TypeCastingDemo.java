package TypeCasting;

public class TypeCastingDemo {

	public static void main(String[] args) {

      /*Type Casting: Convert data from one data type to another data type is call type casting.
       * 1.Upcasting/Widening : convert lower data type into higher data type (larger)
       * 2.Downcasting/narrowing: convert higher data type into lower data type (higher to smaller)
       * Let see in the Primitive data type casting
       * byte ,short ,char, int,long, float,double
       * 
       */
		int a =10;
		double d=15.5;
		long l=12345;
		//upcasting:lower to higher(larger)
		long l1=a;//upcasting (automatic is done);
		float f=l;
		
		//downcasting
		double d2=(double)f;
		
				
	}

}
