package java8Features.RevisionFunctionalnterfaces;


interface Iadd<T>  //type safe generics
{
	String info(T t1, T t2);
}

public class LambdaPassingForInterFace {
	
	public static void main(String[] args) {
		
		Iadd<String> I1 = (a,b) -> {
		
			String str=a.concat(b);
			
			return str;
		};
		
	String result =	I1.info("Anand ", "Samadhan ");
	
	System.out.println(result);

}
	
}
