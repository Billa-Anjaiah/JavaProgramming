package Arrays;

public class SingleDimensionalArray {

	public static void main(String[] args) {

   // Declaring an array :- Approach 1
		int a[] = new int[5];
   //Adding/assigning values to the an array
		a[0]=100;
		a[1]=200;
		a[2]=300;
		a[3]=400;
		a[4]=500;
//Approach 2
  int b[]= {100,200,300,400,500};
  
  //Reading single value from an arry
  System.out.println("Index 3 value of a array is "+a[3]);
  System.out.println("Index 4  value of b array is "+b[4]);
	
  //Reading multiple values using normal for loop and Enhanced/ for..each loop
  
    //Normal for loop
    for(int i=0;i<a.length;i++) {
    	System.out.println(a[i]);
    }
  System.out.println("--------------------");
    //for..each loop
   for(int x:b) {
	   System.out.println(x);
   }
	}
}
