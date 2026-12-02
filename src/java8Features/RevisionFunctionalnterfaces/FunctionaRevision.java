package java8Features.RevisionFunctionalnterfaces;

import java.util.function.Function;

public class FunctionaRevision {
	
	public static void main(String[] args) {
		
		Function<String, Integer> prod = (g) -> {return g.length();};
		
		//inside the Function it will take 2 inputs take one type of data and that data Convert into Another Type 
		//Possible to Take Same Input and also return same output
		//inside the Function 
		
		int a =prod.apply("dnana");
		
		System.out.println(a);
	}

}
