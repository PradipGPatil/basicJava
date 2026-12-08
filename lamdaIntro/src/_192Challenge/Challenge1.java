package _192Challenge;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Write the following anonymous class that you can see on screen, as a lambda expression.
//Try to do it manually on your own, rather than relying on IntelliJ's tools to do it for you. 
//This will help you understand lambdas better.



public class Challenge1 {
	
	public static void main(String[] args) {
		String parts="Part1 part2 part3";
		var a=parts.split(" ");

		
		Arrays.asList(a).forEach(s->System.out.println(s.toString()));
		
	}


}
