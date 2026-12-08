package _184AnanomusClass;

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
		
		System.out.println(" with pigLatin Name ");
		
		addPigLatinName(storeEmployees);
	}
	
	public static void addPigLatinName(List<? extends StoreEmployee> list) {
	// this class we can create whenever we need to add some derived field
		// which is used only in method. i do not want to create some derived class in package
		// this class is exits for 1 specific purpose only
		class DecoratedEmployee extends StoreEmployee implements Comparable<DecoratedEmployee>{
			String lastName="Piggy";
			// outer class can access the private field
			private String pigLatinName;
			private Employee originalInstance;
			
			public DecoratedEmployee(String pigLatinName, Employee originalInstance) {
				this.pigLatinName = pigLatinName+" "+lastName;
				this.originalInstance = originalInstance;
			}

			@Override
			public String toString() {
				return originalInstance.toString() + " " +pigLatinName;
			}

			@Override
			public int compareTo(DecoratedEmployee o) {
				// TODO Auto-generated method stub
				return pigLatinName.compareTo(o.pigLatinName);
			}
					
		}

		List<DecoratedEmployee> newList=new ArrayList<>(list.size());
		for(var employee:list) {
			String name=employee.getName();
			String pigLatin=name.substring(1)+name.charAt(0)+"ay";
			newList.add(new DecoratedEmployee(pigLatin, employee));
		}
		newList.sort(null);
		for(var dEmployee:newList) {
			System.out.println(dEmployee.originalInstance.getName()+" "+dEmployee.pigLatinName);
		}
	}
}
