package Programs;

public class MissingNumberInAnArray {

	public static void main(String[] args) {
		/*Prerequisites: 
		 should not be duplicates numbers
		 should not be sorted order
		 should be in proper range		
		*/
		int a[]= {1,2,3,4,5,7,8,9,10};
		int TotalArraySum=0;
		for(int i=0;i<a.length;i++) {
			TotalArraySum+=a[i];
		}
		System.out.println("Sum of elements in array:"+TotalArraySum);
		
		int rangeSum=0;
		for(int i=0;i<=10;i++) {
			rangeSum+=i;
		}
		System.out.println("Sum of range elements in array:"+rangeSum);
		System.out.println("Missing Number in array:"+(rangeSum-TotalArraySum));

	}

}
