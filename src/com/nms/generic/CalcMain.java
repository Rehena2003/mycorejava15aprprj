package com.nms.generic;

public class CalcMain {

	public static void main(String[] args) {
		
		Integer[] intNumbers = { 10,20,34,46,56,70 };
		
		Calc<Integer> intVal = new Calc<>(intNumbers);
		
	    System.out.println("Integer average : " + intVal.average());
	
	/*
	 * String[] arrStr = { "A","B","C","D" };
	 * 
	 * Calc<String> StrVal = new Calc<>(arrStr);
	 * 
	 */
        Float[] fNumbers = { 10f,20f,34f,46f,56f,70f,80f };
		
		Calc<Float> fVal = new Calc<>(fNumbers);
		
	    System.out.println("Float average : " + fVal.average()); 
	
	
	

	}

}
