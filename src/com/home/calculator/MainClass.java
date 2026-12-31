package com.home.calculator;

public class MainClass {

	public static void main(String[] args) {
		
		OurCalCulator ourCalCulator = new OurCalCulator();
		
		ourCalCulator.calculate(20, 10, new CalAdd());
	

	}

}
