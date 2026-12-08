package _188LamdaSyntax;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class Main {
	public static void main(String[] args) {
		
		List<String> list=new ArrayList<>(List.of(
				"alpha","bravo","charlie","delta"
				));
		for(String s: list) {
			System.out.println(s);
		}
		System.out.println("---------");
		// parthsis not request when we have 1 parameter
		list.forEach(s->System.out.println(s));
		// for each method the consumer interface
		var my=new Consumer<String>() {

			@Override
			public void accept(String t) {
				System.out.println(t);
				
			}
			
		};
		System.out.println(" Start: my result");
		list.forEach(my);
		System.out.println(" End: my result");
		
		System.out.println("--------");
		String perfix="nato ";  // we are not allow to modifiy this variable . should be final or effectivally final
		//String myString="ecnlocsing methdo string"; this will give error
		list.forEach((var myString)->{
			char first=myString.charAt(0);
			System.out.println(perfix+ myString+" means "+ first);
			
		});
		//System.out.println(myString); can not access the local variable
	}

}
