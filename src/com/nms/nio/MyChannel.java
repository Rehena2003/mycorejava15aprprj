package com.nms.nio;


import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

public class MyChannel {

	public static void main(String[] args) throws IOException {
		
		
		RandomAccessFile file = 
				new RandomAccessFile("C:/Users/Admin/Documents/sqlfunction.txt","r");
		        FileChannel fileChannel =
		        		 file.getChannel();
        
		ByteBuffer byteBuffer = ByteBuffer.allocate(512);
		while  (fileChannel.read(byteBuffer) > 0 ) {
			byteBuffer.flip();
			while (byteBuffer.hasRemaining()) {
				System.out.println((char)byteBuffer.get());
			}
		}
		
		file.close();
	}

}
