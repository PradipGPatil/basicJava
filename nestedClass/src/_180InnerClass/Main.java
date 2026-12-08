package _180InnerClass;

import java.util.ArrayList;
import java.util.List;

import _180InnerClass.StoreEmployee.StoreComparator;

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
		
		System.out.println("=== store member ====");
	
		List<StoreEmployee> storeEmployees=new ArrayList<>(
				List.of(
				 new StoreEmployee(10015, "Meg", 2019, "Target"),
				 new StoreEmployee(10515, "Joe", 2021, "Walmart"),
				 new StoreEmployee(10105, "Tom", 2022, "Macys"),
				 new StoreEmployee(10215, "Marty", 2018, "Walmart"),
				 new StoreEmployee(10322, "Bud", 2016, "Target")
						)
				);
		
		var genericEmployee=new StoreEmployee();
		var compartor= genericEmployee.new StoreComparator<>();
		storeEmployees.sort(compartor);
		
		for (StoreEmployee e: storeEmployees) {
			System.out.println(e);
		}
		
		
	}
}
