package _179StaticNestedClass;

import java.util.ArrayList;
import java.util.List;

import _180InnerClass.StoreEmployee;

public class Main {

	public static void main(String[] args) {
		List<Employee> emplyees=new ArrayList<>(List.of(
				
				new Employee(10001, "Ralph", 2015),
				new Employee(10005, "Carole", 2021),
				new Employee(10022, "Jane", 2013),
				new Employee(13151, "Laura", 2020),
				new Employee(10050,"Jim",2018)
				
				));
		
//		var compartor=new EmployeeComparator<>();
//		emplyees.sort(compartor);
		
		emplyees.sort(new Employee.EmployeeComparator<>("yearstarted").reversed());
		
		for(Employee e:emplyees) {
			System.out.println(e);
		}
		

	}
}
