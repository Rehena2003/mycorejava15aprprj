package com.nms.io.serialize;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class BookDeserialize {

	public static void main(String[] args) throws ClassNotFoundException{
		
		Book bookObj = null;
		String filename = "Books.ser";
		
		try {
			FileInputStream file = new FileInputStream(filename);
			ObjectInputStream objIn =
					new ObjectInputStream(file);
			
			bookObj = (Book) objIn.readObject();
			objIn.close();
			file.close();
			
			objIn.close();
			file.close();
			
			System.out.println("Object deserialized : ");
			System.out.println(bookObj);
			
			
			
		} catch (IOException e) {
			System.out.println(e.getMessage());
			
		
		}

	}

}
