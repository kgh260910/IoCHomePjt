package com.home.calculator;

public class MainClass {

	public static void main(String[] args) {
		
		OurCalCulator ourCalCulator = new OurCalCulator();
		
		ourCalCulator.calculate(20, 10, new CalAdd());
		ourCalCulator.calculate(20, 10, new CalSub());
		ourCalCulator.calculate(20, 10, new CalMul());
		ourCalCulator.calculate(20, 10, new CalDiv());
	
	}

}
