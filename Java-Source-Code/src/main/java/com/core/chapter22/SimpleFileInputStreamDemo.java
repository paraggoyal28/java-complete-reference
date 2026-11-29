package com.core.chapter22;

import com.core.chapter21.FileInputStreamDemo;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class SimpleFileInputStreamDemo {
	public static void main(String[] args) {

		File myFile = new File("Java-Source-Code\\src\\main\\java\\com\\core\\chapter22\\SimpleFileInputStreamDemo.java");

		try (FileInputStream file = new FileInputStream(myFile)) {
			int ch;
			int n = 25;

			byte b[] = new byte[n];

			if (file.read(b, n/2, n/2) != n/2) {
				System.err.println("Error reading file");
			}

			System.out.println(new String(b, 0, n));

		} catch (IOException ioException) {
			System.err.println(ioException.getMessage());
		}
	}
}
