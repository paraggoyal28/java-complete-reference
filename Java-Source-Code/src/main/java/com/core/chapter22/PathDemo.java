package com.core.chapter22;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;

public class PathDemo {
	public static void main(String[] args) {
		Path filePath = Path.of("notes.txt");

		System.out.println("Path: " + filePath);
		System.out.println("Absolute path: " + filePath.toAbsolutePath());
		System.out.println("Parent: " + filePath.getParent());

		if (Files.exists(filePath)) {
			System.out.println("File exists");
		} else  {
			System.out.println("File does not exist");
		}

		try {
			if (Files.isHidden(filePath)) {
				System.out.println("File is hidden");
			} else {
				System.out.println("File is not hidden");
			}
		} catch (IOException e) {
			System.out.println("I/O error: " + e);
		}

		Files.isWritable(filePath);
		System.out.println("File is writeable");

		Files.isReadable(filePath);
		System.out.println("File is readable");

		try {
			BasicFileAttributes attributes =
					Files.readAttributes(filePath, BasicFileAttributes.class);

			if (attributes.isDirectory()) {
				System.out.println("This file is a directory");
			} else {
				System.out.println("This file is not a directory");
			}

			if (attributes.isRegularFile()) {
				System.out.println("This file is a normal file");
			} else {
				System.out.println("This file is not a normal file");
			}

			if (attributes.isSymbolicLink()) {
				System.out.println("The file is a symbolic link");
			} else {
				System.out.println("The file is not a symbolic link");
			}

			System.out.println("File last modified: " + attributes.lastModifiedTime());
			System.out.println("File size: " + attributes.size() + " bytes.");
		} catch (IOException e) {
			System.err.println("Error reading attributes: " + e);
		}
	}
}
