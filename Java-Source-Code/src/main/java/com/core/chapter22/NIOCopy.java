package com.core.chapter22;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class NIOCopy {
	public static void main(String[] args) {
		if (args.length != 2) {
			System.out.println("Usage: Copy From to");
			return;
		}

		try {
			Path source = Path.of(args[0]);
			Path target = Path.of(args[1]);

			// Copy the file
			Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
		} catch (InvalidPathException e) {
			System.err.println("Path Error: " + e.getMessage());
		} catch (IOException e) {
			System.err.println("IO Error: " + e.getMessage());
		}
	}
}
