package com.nms.reflect;

public class MyReflect1 {
	
    static int count = 0;
	public MyReflect1() {
		
		System.out.println("Object created");
		count++;
		System.out.println("Total objects : " + count);
	}
	public static int getCount() {
		return count;
	}
	
	public void display() {
		System.out.println("Display");
	}
	
	
   

}
