package com.core.chapter22;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class ByteArrayOutputStreamDemo {
	public static void main(String[] args) {
		ByteArrayOutputStream f = new ByteArrayOutputStream();
		String s = "This should end up in the array";
		byte buf[] = s.getBytes();
		try {
			f.write(buf);
		} catch (IOException e) {
			System.err.println("Error writing to file");
			return;
		}

		System.out.println("Buffer as a string");
		System.out.println(f.toString());
		System.out.println("Into array ");
		byte b[] = f.toByteArray();
		for (int i = 0; i < b.length; ++i) {
			System.out.print((char) b[i]);
		}
		System.out.println("\n To an output stream");

		// use try with resources to manage file stream
		try (FileOutputStream f2 = new FileOutputStream("testoutput.txt")) {
			f.writeTo(f2);
		} catch (IOException ioException) {
			System.err.println("IO Error "  + ioException.getMessage());
			return;
		}

		System.out.println("Doing a reset");
		f.reset();
		for (int i = 0; i < 3; ++i) f.write('X');
		System.out.println(f.toString());
	}

}
