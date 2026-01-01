package Arrays;

public class ObjectArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      Object a[]= {100,10.5,'A',"Welcome",true};
      for(Object x:a) {
    	  System.out.println(x);
      }
      
      System.out.println("-------------------------------------");
      
      for(int i=0;i<=a.length-1;i++) {
    	  System.out.println(a[i]);
      }
      
	}

}
