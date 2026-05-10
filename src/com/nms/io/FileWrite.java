package com.nms.io;

import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileWrite {

	public static void main(String[] args) throws IOException{
		
		
		DataInputStream dis = new DataInputStream(System.in);
		FileOutputStream fout = new FileOutputStream("source.txt");
		BufferedOutputStream outBuf = new BufferOutputStream(fout,1024);
		

	}

}
