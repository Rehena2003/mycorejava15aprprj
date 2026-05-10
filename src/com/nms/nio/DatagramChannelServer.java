package com.nms.nio;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.DatagramChannel;

public class DatagramChannelServer {

	public static void main(String[] args) throws IOException {
		
		DatagramChannel server = DatagramChannel.open();
		
		InetSocketAddress iAddress = 
				new InetSocketAddress("localhost",8989);
		
		server.bind(iAddress);
		
		System.out.println("Server Started : " + iAddress);
		
		ByteBuffer buf = ByteBuffer.allocate(1024);
		
		SocketAddress remoteAddress = server.receive(buf);
		
		buf.flip();
		int limits = buf.limit();
		byte bytes[] = new byte[limits];
		
		buf.get(bytes, 0, limits);
		
		String message = new String(bytes);
		
		System.out.println("Client at " + remoteAddress
				+ "message sent : " + message);
		
		server.send(buf, remoteAddress);
		
		server.close();
		

	}

}
