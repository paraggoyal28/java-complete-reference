package com.core.chapter23;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressTest {
	public static void main(String[] args) throws UnknownHostException  {
		InetAddress address = InetAddress.getLocalHost();
		System.out.println(address);
		address = InetAddress.getByName("www.google.com");
		System.out.println(address);
		InetAddress[] SW = InetAddress.getAllByName("www.nba.com");
		for (InetAddress add : SW) {
			System.out.println("Address: " + add);
		}
	}
}
