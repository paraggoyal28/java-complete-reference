package com.core.chapter22;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class SimpleFileOutputStreamDemo {
	public static void main(String[] args) {
		String source = "Now is the time for all good men\n" +
				" to come to the aid of their country\n" +
	    		" and pay their taxes.\n";
	    byte buf[] = source.getBytes();

		try(FileOutputStream f0 = new FileOutputStream("file1.txt");
			FileOutputStream f1 = new FileOutputStream("file2.txt")) {
			// write to first file
			f1.write(buf);

			for (int i = 0 ; i < buf.length; i += 2) {
				f0.write(buf[i]);
			}
			int n = buf.length;

			byte[] readBuf = new byte[n];

			FileInputStream inputStream = new FileInputStream("file2.txt");

			if (inputStream.read(readBuf) != n) {
				System.err.println("Cannot read file1 bytes");
			}

			System.out.println(new String(readBuf, 0, n));
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
	}
}
