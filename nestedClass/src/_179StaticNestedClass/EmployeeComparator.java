package _179StaticNestedClass;

import java.util.Comparator;

public class EmployeeComparator <T extends Employee> implements Comparator<Employee>{

	@Override
	public int compare(Employee o1, Employee o2) {
		// outside comparator has disadventage like it can not access private properties of the class
		return o1.getName().compareTo(o2.getName());
	}

}
