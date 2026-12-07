package com.core.chapter23;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HttpUrlDemo {
  public static void main(String[] args) throws Exception {
    URL hp = new URL("http://www.google.com");

    HttpURLConnection hpCon = (HttpURLConnection) hp.openConnection();

    // Display request method
    System.out.println("Request method is: " + hpCon.getRequestMethod());

    // Display response code
    System.out.println("Response code is: " + hpCon.getResponseCode());

    // Dusplay response message
    System.out.println("Response Message is: " + hpCon.getResponseMessage());

	// Get a list of header fields and a set of header keys
	Map<String, List<String>> hdrMap = hpCon.getHeaderFields();
	Set<String> hdrFields = hdrMap.keySet();

	System.out.println("\n Here is the header:");

	// Display all header keys and values
	for (String k: hdrFields) {
		System.out.println("Key: " + k + " Value: " + hdrMap.get(k));
	}
  }
}
