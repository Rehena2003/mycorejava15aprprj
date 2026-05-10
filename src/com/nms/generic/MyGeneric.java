package com.nms.generic;

public class MyGeneric<T> {
	
	
	T myVar;

	public MyGeneric(T myVar) {
		this.myVar = myVar;
	}

	public T getMyVar() {
		return this.myVar;
	}
	
	
	

}
