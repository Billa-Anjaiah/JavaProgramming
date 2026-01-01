package OOPS;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		s1.sid=100;
		s1.sname="Sujeeth";
		s1.sgrade='A';
		s1.sschoolname="St Marry School     ";
		s1.printData();
		
		
		Student s2 = new Student();
		s2.sid=101;
		s2.sname="Subhash";
		s2.sgrade='B';
		s2.printData();
	}

}
