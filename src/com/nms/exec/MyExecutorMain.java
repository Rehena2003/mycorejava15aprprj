package com.nms.exec;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MyExecutorMain {

	public static void main(String[] args) {
		
		
		MyTask task1 = new MyTask("Good morning NMS");
		
		// creating ExecutorService class object
		
		ExecutorService executorService = Executors
				.newFixedThreadPool(4);
		
		Future<String> result = executorService.submit(task1);
		
		try {
			System.out.println(result.get());
		}
		catch (InterruptedException | ExecutionException e) {
			System.out.println("Error while executing the submitted task ");
			e.printStackTrace();
			
		}
		executorService.shutdown();
		
	}

}
