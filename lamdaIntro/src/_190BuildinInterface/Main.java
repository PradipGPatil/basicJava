package _190BuildinInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;

public class Main {
	public static void main(String[] args) {
		
		List<String> list=new ArrayList<>(List.of(
				"alpha","bravo","charlie","delta"
				));
		for(String s: list) {
			System.out.println(s);
		}
		// ctrl + click to check which method has been inferred
		int result=calculator((a,b)->a+b,5, 2);
		
		var coords=Arrays.asList(
				new double[] {47.2160,-95.2348},
				new double[] {29.1566,-89.2495},
				new double[] {35.1556,-90.0659}
				);
		
		// List implement collect and collection interface implement iterrable interface where we can forEach method
	//	Performs the given action for each element of the Iterable until all elements have been processed or the action throws an exception.
		coords.forEach(s->System.out.println(Arrays.toString(s)));
		
		BiConsumer<Double, Double> p1=(lat,lng)->{
			System.out.printf("[ lat: %.3f lon:%.3f]%n",lat,lng);
		};
		
		var firstPoint=coords.get(0);
		processPoing(firstPoint[0], firstPoint[1], p1);
		
		System.out.println("--------");
		// consumer
		coords.forEach(s->processPoing(s[0], s[1], p1));
		
	//binary consumer
		coords.forEach(s->processPoing(s[0], s[1], 
				(lat,lng)->{
					System.out.printf("[ lat: %.3f lon:%.3f]%n",lat,lng);
				}
				));
		
		//predict
		list.removeIf(s->s.equalsIgnoreCase("bravo"));
		list.forEach(s->System.out.println(s));
		list.addAll(List.of("echo","easy","earnest"));
		list.forEach(s->System.out.println(s));
		
		System.out.println(" ------ ");
		list.removeIf(s->s.startsWith("ea"));
		list.forEach(s->System.out.println(s));
	}
	
	public static <T> T calculator(BinaryOperator<T>function, T value1, T value2) {
		T result=function.apply(value1, value2);
		System.out.println("Result of operation : "+ result);
		return result;
	}
	
	public static <T> void processPoing(T t1, T t2,BiConsumer<T, T>consumer) {
		consumer.accept(t1, t2);
	}

}
