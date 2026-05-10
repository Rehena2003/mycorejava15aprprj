package com.nms.io.serialize;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class BookMain {
	
	public static void main(String[] args) {
		Book b1 = new Book(1, "The Kite Runner", "Self Help",101);
		Book b2 = new Book(2, "The Secret", "Self Help",102);
		String filename = "books.ser";
		try {
			FileOutputStream file = new FileOutputStream(filename);
			ObjectOutputStream objOut =
					new ObjectOutputStream(file);
			objOut.writeObject(b1);
			objOut.writeObject(b2);
			
			objOut.close();
			file.close();
			
		} catch (IOException e) {
			System.out.println(e.getMessage());
			
		}
		
		
		
	}

	
	
	
	
	
	

}
