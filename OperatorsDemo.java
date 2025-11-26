package day2.operators;

public class OperatorsDemo {

	public static void main(String args[]) {
		
		int a = 10 , b = 20;
		int c = a + b;
		
		System.out.println("Addition of two numbers is : " + (a + b));
		System.out.println("Addition of two numbers is : " + c);
		
		c = a - b;
		System.out.println("Subtraction of two numbers is : " + c);
		
		c = a * b;
		System.out.println("Multiplication of two numbers is : " + c);
		
		double d = b / a;
		System.out.println("Division of two numbers is : " + d);
		
		
		System.out.println("=================================");
		
		System.out.println(a);
		
		System.out.println(++a - --a + ++a - a--);  //a = a + 1;
		
		//3 1 3 3 2 1 1 3 3 3 2 3 3 1 
		// 3 - 8
		// 1 - 4
		// 2 - 2
		
		//System.out.println(a);  // output?
		
		System.out.println(b > a);

		
	}
	
}














