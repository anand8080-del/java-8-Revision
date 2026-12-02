package java8Features.RevisionFunctionalnterfaces;

import java.util.function.Consumer;

public class ConsumerRevision {
	
	public static void main(String[] args) {
		
		Consumer<String> str = (s) ->  {System.out.println(s.toUpperCase());};
		
		//Consumer<Integer> inte = (i) -> {System.out.println(i*i*i*i*i);};
		
		Consumer<String> str1 = (t) -> {System.out.println(t.toLowerCase());};
 		
		str.accept("maharashtra");
		
		str1.accept("dfghjk");
		
		//inte.accept(3);
		
		
		
           Consumer<String> res =  str1.andThen(str);
           
           
          res.accept("Ayush Sir");
	}

}
