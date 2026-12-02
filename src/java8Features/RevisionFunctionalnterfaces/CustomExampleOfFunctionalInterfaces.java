package java8Features.RevisionFunctionalnterfaces;

import java.util.function.Function;

class Student
{
	int marks;
	
	public Student(int marks)
	{
		this.marks=marks;
	}
	
	public void marks(int marks)
	{
		this.marks=marks;
	}
}

public class CustomExampleOfFunctionalInterfaces {
	
	public static void main(String[] args) {
		
		Student ss = new Student(222);
		
		Function<Integer, String> result = (i) -> {
			
			if(ss.marks>35)
			{
				return "Student Passed";
			}
			else 
			{
				return "Student Failed";
			}
		};
		
		String resul = result.apply(100);
		
		System.out.println(resul);
		
	}

}
