package com.nms.generic;

public class MyGenericMain {
	
	
	static <T> void genericGetValue(T element) {
		System.out.println(element.getClass().getName() + " = " + element );
	}

	public static void main(String[] args) {
		MyGeneric<Integer> intVar =
				new MyGeneric<Integer>(25);
		
		System.out.println("Integer object - " + intVar.getMyVar());
		
		genericGetValue(11);
		
		MyGeneric<String> StrVar =
				new MyGeneric<String>("Hey it works");
		
		System.out.println("String object - " + StrVar.getMyVar());
		
		
		genericGetValue(11.45);
		genericGetValue("I am a generic method");

	}

}
