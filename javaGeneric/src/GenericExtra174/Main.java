package GenericExtra174;

import java.util.ArrayList;
import java.util.List;

public class Main {

	public static void main(String[] args) {
		int studentCount=10;
		List<Student> students=new ArrayList<Student>();
		for(int i=0;i<studentCount;i++) {
			students.add(new Student());			}
		students.add(new LPAStudent());
		printList(students);
		
		List<LPAStudent> lpastudents=new ArrayList<LPAStudent>();
		for(int i=0;i<studentCount;i++) {
			students.add(new LPAStudent());	
		}
		//printList(lpastudents);
	}
	
	// this methodn will accept only studnet not LPAStudnet . it uses refers of studnet only . 
	public static void printList(List<Student> students) {
		for (var student: students) {
			System.out.println(student);
		}
		System.out.println();
	}
}
