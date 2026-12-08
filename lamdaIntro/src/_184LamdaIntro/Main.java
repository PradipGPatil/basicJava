package _184LamdaIntro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
	
	// inner class default static
	record Person(String firstName, String lastName) {

		@Override
		public String toString() {
			return firstName + " " + lastName;
		}
		
	};
	
	public static void main(String[] args) {
		
		// Arrays.aslist return fixes size fixed size wrapper backed by original array
		//you update the element by  using update but add or remove will throw the exception
		List<Person> people=new ArrayList<>(Arrays.asList(
				new Main.Person("Lucy", "Van Pelt"),
				new Person("Sally","Brown"),
				new Person("Linus","Van Pelt"),
				new Person("Peppermint", "Patty"),
				new Person("Charlie", "Brown")
				));
		
//		var comparatorLastName=new Comparator<Person>() {
//
//			@Override
//			public int compare(Person o1, Person o2) {
//				// TODO Auto-generated method stub
//				return o1.lastName.compareTo(o2.lastName);
//			}
//		};
		people.sort(new Comparator<Person>() {

			@Override
			public int compare(Person o1, Person o2) {
				// TODO Auto-generated method stub
				return o1.lastName.compareTo(o2.lastName);
			}
		});
		people.sort((o1,o2)->o1.lastName.compareTo(o2.lastName));
		System.out.println(people);
		
		//@FunctionalInterface
		interface EnhanceComparator<T> extends Comparator<T>{
			
			int secondLevel(T o1, T o2);
		}
		
		var comparatorMixed=new EnhanceComparator<Person>() {

			@Override
			public int compare(Person o1, Person o2) {
				int result=o1.lastName.compareTo(o2.lastName);
				return (result==0? secondLevel(o1, o2):result);
			}

			@Override
			public int secondLevel(Person o1, Person o2) {
				// TODO Auto-generated method stub
				return o1.firstName.compareTo(o2.firstName);
			}
			
		};
		// we can not use lamda expression here since interface is not functional interface
		people.sort(comparatorMixed);
		System.out.println(people);
	}
	

}
