package com.nms.generic;

public class Calc <T extends Number> {
	
	T[] numbers;

	public Calc(T[] numbers) {
		this.numbers = numbers;
	}
	
	
	double average() {
		double sum = 0.0;
		
		for(T n: numbers) {
			sum += n.doubleValue();
			
		}
		
		return sum/numbers.length;
	}

	

}
