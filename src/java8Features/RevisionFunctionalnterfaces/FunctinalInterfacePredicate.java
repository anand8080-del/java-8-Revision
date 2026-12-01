package java8Features.RevisionFunctionalnterfaces;

import java.util.function.Predicate;

public class FunctinalInterfacePredicate {
	
	public static void main(String[] args) {
		
		
		
		Predicate<String> str = (i) -> {
			
			StringBuffer strbf = new StringBuffer(i);
			
			String res =strbf.reverse().toString();
			
			return i.equals(res);
			
			};
			
			System.out.println(str.test("appa"));
	}

}
