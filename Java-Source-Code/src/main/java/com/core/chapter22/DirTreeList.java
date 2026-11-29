package com.core.chapter22;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;

// create a custom version of SimpleFileVisitor that overrides
// the visitFile() method
class MyFileVisitor extends SimpleFileVisitor<Path> {
	public FileVisitResult visitFile(Path path, BasicFileAttributes attributes) {
		System.out.println(path);
		return FileVisitResult.CONTINUE;
	}
}

public class DirTreeList {
	public static void main(String[] args) {
		String dirname = "MY-DIR";
		System.out.println("Directory tree starting with " + dirname);

		try {
			Files.walkFileTree(Path.of(dirname), new MyFileVisitor());
		} catch (IOException e) {
			System.err.println("I/O Error");
		}
	}
}
