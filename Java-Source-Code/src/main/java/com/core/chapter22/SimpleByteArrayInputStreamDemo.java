package com.core.chapter22;

import java.io.ByteArrayInputStream;

public class SimpleByteArrayInputStreamDemo {
	public static void main(String[] args) {
		String tmp = "ABCDEFGHIJKLMNOPQ";
		byte b[] = tmp.getBytes();

		ByteArrayInputStream input1 = new ByteArrayInputStream(b);
		System.out.println(new String(input1.readAllBytes(), 4, 9));
		ByteArrayInputStream input2 = new ByteArrayInputStream(b, 2, 8);
		System.out.println(new String(input2.readAllBytes(), 1, 2));

	}
}
