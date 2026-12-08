package _184AnanomusClass;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RunMethods {
	public static void main(String[] args) {
		
		List<StoreEmployee> storeEmployees=new ArrayList<>(
				List.of(
				 new StoreEmployee(10015, "Meg", 2019, "Target"),
				 new StoreEmployee(10515, "Joe", 2021, "Walmart"),
				 new StoreEmployee(10105, "Tom", 2022, "Macys"),
				 new StoreEmployee(10215, "Marty", 2018, "Walmart"),
				 new StoreEmployee(10322, "Bud", 2016, "Target")
						)
				);

		// uses top level class
		var c0=new EmployeeComparator<StoreEmployee>();
		// uses static nested class
		var c1=new Employee.EmployeeComparator<StoreEmployee>();
		//uses inner class
		var c2=new StoreEmployee().new StoreComparator<StoreEmployee>();
		
		// using local class
		
		class NameSort<T> implements Comparator<StoreEmployee>{

			@Override
			public int compare(StoreEmployee o1, StoreEmployee o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}
			
		}
		
		
		// using anonymous class
		// at first glance look like we are creating instance of interface, remove{} to see error message
		// os haveing {} tell java i am not creating instance of interface. but using special syntax which will 
		// create a anonymous class which implment comparator
		var c4=new Comparator<StoreEmployee>() {

			@Override
			public int compare(StoreEmployee o1, StoreEmployee o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}} ;
		
		var c3=new NameSort<StoreEmployee>();
		
		sortIt(storeEmployees, c0);
		sortIt(storeEmployees, c1);
		sortIt(storeEmployees, c2);
		sortIt(storeEmployees, c3);
		sortIt(storeEmployees, c4);
		sortIt(storeEmployees, new Comparator<StoreEmployee>() {

			@Override
			public int compare(StoreEmployee o1, StoreEmployee o2) {
				// TODO Auto-generated method stub
				return o1.getName().compareTo(o2.getName());
			}});
	}

	public static <T> void sortIt(List<T> list,Comparator<? super T>comparator) {
		System.out.println("Sorting with Comparator: "+comparator.toString());
		list.sort(comparator);
		for(var employee:list) {
			System.out.println(employee);
		}
		
	}
}
