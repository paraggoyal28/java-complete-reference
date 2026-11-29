package com.core.chapter22;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;

public class NIOStreamWrite {
	public static void main(String[] args) {
		// Open the file and obtain a stream linked to it.
		try (OutputStream fout = new BufferedOutputStream(Files.newOutputStream(Path.of("test3.txt")))) {
			// Write some butes to the stream
			for (int i = 0; i < 26; ++i) {
				fout.write((byte) ('A' + i));
			}
		} catch (InvalidPathException invalidPathException) {
			System.err.println(invalidPathException.getMessage());
		} catch (IOException ioException) {
			System.err.println(ioException.getMessage());
		}
	}
}
