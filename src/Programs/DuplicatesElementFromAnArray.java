package Programs;

public class DuplicatesElementFromAnArray {

	public static void main(String[] args) {
		int a[]= {100,200,100,300,100,400,100,200};
		int count=0;
		int duplicate_number=200;
		for(int i=0;i<a.length; i++) {
			if(a[i]==duplicate_number) {
				count++;
			}
		}
		System.out.println("The number of Duplicates count:"+count);

	}

}
