package com.home.calculator;

public class OurCalCulator {
	
	public void calculate(int n1, int n2, ICalculator iCalculator) {
		int result = iCalculator.doOperator(n1, n2);
		System.out.println("result: " + result);
	}

}
