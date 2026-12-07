package com.core.chapter23;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;

public class UCDemo {
	public static void main(String[] args) throws IOException {
		int c;
		URL hp = new URL("https://leetcode.com");
		URLConnection hpCon = hp.openConnection();
		// get date
		long d = hpCon.getDate();
		if (d == 0) {
			System.out.println("No date information available");
		} else {
			System.out.println("Date: " + new Date(d));
		}

		// get content type
		System.out.println("Content Type: " + hpCon.getContentType());

		// get expiration time
		d = hpCon.getExpiration();
		if (d == 0) {
			System.out.println("No expiration information");
		} else {
			System.out.println("Expiration: " + new Date(d));
		}

		// get last modified time
		d = hpCon.getLastModified();
		if (d == 0) {
			System.out.println("No last modified information");
		} else {
			System.out.println("Last modified: " + new Date(d));
		}

		// get content length
		long len = hpCon.getContentLengthLong();
		if (len == -1) {
			System.out.println("Content length unavailable");
		} else {
			System.out.println("Content length: " + len);
		}

		if (len != 0) {
			System.out.println("====Content=====");
			InputStream inputStream = hpCon.getInputStream();
			while ((c = inputStream.read()) != -1) {
				System.out.print((char) c);
			}
			inputStream.close();
		} else {
			System.out.println("No content available");
		}
	}
}
