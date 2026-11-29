package com.core.chapter22;

import java.io.*;
import java.nio.file.*;

public class ShowFile {
	public static void main(String[] args) {
		int i;

		// First, confirm that a filename has been specified.
		if (args.length != 1) {
			System.out.println("Usage: ShowFile filename");
			return;
		}

		// Open the file and obtain a stream linked to it
		try (InputStream fin = Files.newInputStream(Path.of(args[0]))) {
			do {
				i = fin.read();
				if (i != -1) {
					System.out.print((char) i);
				}
			} while (i != -1);
		} catch (InvalidPathException invalidPathException) {
			System.err.println(invalidPathException.getMessage());
		} catch (IOException ioException) {
			System.err.println(ioException.getMessage());
		}
	}
}
