package com.core.chapter23;

import java.io.InputStream;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpHeaders;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class HttpClientDemo {
	public static void main(String[] args) throws Exception{
		// Obtain a client that uses the default settings
		HttpClient myHC = HttpClient.newHttpClient();

		// Create a request
		HttpRequest myReq = HttpRequest.newBuilder(
				new URI("https://leetcode.com/problems/binary-tree-level-order-traversal/?envType=study-plan-v2&envId=top-interview-150")
		).build();

		// Send the request and get the response. Here an InputStream is used for the body
		HttpResponse<InputStream> myResp = myHC.send(myReq,
				HttpResponse.BodyHandlers.ofInputStream());

		// Display the response code and response method
		System.out.println("Response code: =" + myResp.statusCode());
		System.out.println("Request Method: " + myReq.method());

		// get headers from the response
		HttpHeaders hdrs = myResp.headers();

		// Get a map of headers
		Map<String, List<String>> hdrMap = hdrs.map();
		Set<String> hdrField = hdrMap.keySet();

		System.out.println("\n Here is the header: ");

		// Display the header keys and values
		for (String k: hdrField) {
			System.out.println("Key: " + k + " and Value: " + hdrMap.get(k));
		}

		// Display the body
		System.out.println("\n Here is the body");

		InputStream responseBody = myResp.body();
		int c;
		while ((c = responseBody.read()) != -1) {
			System.out.print((char) c);
		}
		System.out.println();

	}
}
