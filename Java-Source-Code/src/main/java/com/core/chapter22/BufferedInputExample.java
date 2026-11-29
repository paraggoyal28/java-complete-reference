package com.core.chapter22;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;

public class BufferedInputExample {
	public static void main(String[] args) {
		byte[] buffer = new byte[8];
		try (BufferedInputStream bis = new BufferedInputStream(new FileInputStream("test3.txt"))) {

			int bytesRead;
		//	while ((bytesRead = bis.read(buffer)) != -1) {
		//		System.out.println("Read: " + bytesRead + " bytes.");
		//		System.out.println(new String(buffer));
	//		}

			System.out.println(bis.readNBytes(buffer, 1, 4));
			System.out.println(new String(buffer));
			System.out.println(bis.readNBytes(buffer, 2, 5));
			System.out.println(new String(buffer));
			System.out.println(bis.read(buffer, 3, 2));
			System.out.println(new String(buffer));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
