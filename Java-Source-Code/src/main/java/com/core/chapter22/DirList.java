package com.core.chapter22;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NotDirectoryException;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

public class DirList {
	public static void main(String[] args) {
		String dirName = "MY-DIR";

		// Obtain and manage a directory stream within a try block
		try (DirectoryStream<Path> dirStream = Files.newDirectoryStream(Path.of(dirName), "*.java")) {

			System.out.println("Directory of: " + dirName);

			// Because DirectoryStream implements Iterable, we
			// can use a "foreach" loop to display the directory

			for (Path entry: dirStream) {
				BasicFileAttributes attribute =
						Files.readAttributes(entry, BasicFileAttributes.class);

				if (attribute.isDirectory()) {
					System.out.print("<Dir> ");
				} else {
					System.out.print("<File> ");
				}

				System.out.println(entry.getName(1));
			}

		} catch (InvalidPathException invalidPathException) {
			System.err.println(invalidPathException.getMessage());
		} catch (NotDirectoryException notDirectoryException) {
			System.err.println(notDirectoryException.getMessage());
		} catch (IOException ioException) {
			System.err.println(ioException.getMessage());
		}
	}
}
