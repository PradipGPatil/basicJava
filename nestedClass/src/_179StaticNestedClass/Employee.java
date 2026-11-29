package _179StaticNestedClass;

import java.util.Comparator;

public class Employee {
	
	public static class EmployeeComparator <T extends Employee> implements Comparator<Employee>{
		private String sortType;

		public EmployeeComparator() {
			this("name");
		}

		public EmployeeComparator(String sortType) {
			super();
			this.sortType = sortType;
		}



		@Override
		public int compare(Employee o1, Employee o2) {
			// TODO Auto-generated method stub
			if(sortType.equalsIgnoreCase("yearStarted")) {
				return o1.yearStarted-o2.yearStarted;		
			}
			return o1.name.compareTo(o2.name);

		}

	}

	private int employeeId;
	private int yearStarted;
	private String name;

	public Employee() {
		
	}
	
	public Employee(int employeeId,  String name,int yearStarted) {
		super();
		this.employeeId = employeeId;
		this.yearStarted = yearStarted;
		this.name = name;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public String toString() {
		return "%d %-8s %d ".formatted(employeeId, name,yearStarted);
	}
	
}
