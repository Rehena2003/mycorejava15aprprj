package com.nms.exec;

import java.util.concurrent.Callable;

public class MyTask implements Callable<String> {
	
	private String message;

	public MyTask(String message) {
		this.message = message;
	}
	
	
	public String call() throws Exception {
		
		return "Hi from call method. " + message + "!";
	}
	
	
	
	
	

}
