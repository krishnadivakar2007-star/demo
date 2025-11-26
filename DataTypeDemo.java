package day1.basics;

import java.lang.*;

public class DataTypeDemo {
	
	
	//class area
	public static void methodOne() {
		System.out.println("Inside Method One - This is static method");
	}
	
	
	public static void main(String args[]) {
		
		
		//declare the datatypes and demo
		
		//main area
		byte b = 127;
		short s = 32767;
		int x = 30;
		long l = 40;
		
		float f = 66.6f;
		double d = 66.6;
		
		char c = 'z';
		boolean m = true;
		
		System.out.println(b);
		System.out.println(s);
		System.out.println(x);
		System.out.println(l);
		System.out.println(f);
		System.out.println(d);
		System.out.println(c);
		System.out.println(m);
		
		System.out.println("-------------------");
		
		DataTypeDemo.methodOne();
		DataTypeDemo.methodTwo();
		
		
	}
	//class area
	
	
	public static void methodTwo() {
		System.out.println("Inside Method Two - This is static method");
	}
	
}
