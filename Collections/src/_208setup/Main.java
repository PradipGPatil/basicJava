package _208setup;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {
	public static void main(String[] args) {
		List<Contact> emails=ContactData.getData("email");
		List<Contact> phones=ContactData.getData("phone");
		
		printdata("Phone list", phones);
		printdata("Email List", emails);
		
		Set<Contact> emailContact=new HashSet<Contact>(emails);
		Set<Contact> phoneContact=new HashSet<>(phones);
		printdata("Phone contacts", phoneContact);
		printdata("Email contact", emailContact);
		
		
		
	}
	
	public static void printdata(String header,Collection<Contact> contacts) {
		System.out.println("--------------");
		System.out.println(header);
		System.out.println("---------------");
		contacts.forEach(System.out::println);
	}

}
