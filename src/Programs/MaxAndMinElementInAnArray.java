package Programs;

public class MaxAndMinElementInAnArray {

	public static void main(String[] args) {
		int a[]= {50,100,500,40,20,60,10};
		int max=a[0];
		int min=a[0];
		
		for(int i=1;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}if(a[i]<min) {
				min=a[i];
			}
		}
        System.out.println("The Max element in an array:"+max);
        System.out.println("The Min element in an array:"+min);
        
//        for(int j=1;j<a.length;j++) {
//			if(a[j]<min) {
//				min=a[j];
//			}
//		}
//        System.out.println("The Min Element in an array:"+min);
	}

}
