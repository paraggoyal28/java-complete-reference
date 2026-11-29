package com.core.chapter22;

import java.io.File;
import java.util.Comparator;
import java.util.List;

class FileCompare extends File {
	FileCompare(String path) {
		super(path);
	}
}

public class FileCompareDemo {
	public static void main(String[] args) {
		FileCompare file1 = new FileCompare("abc.txt");
		FileCompare file2 = new FileCompare("bcd.txt");
		FileCompare file3 = new FileCompare("efg.txt");
		FileCompare file4 = new FileCompare("fgh.txt");
		FileCompare file5 = new FileCompare("ghj.txt");

		List<FileCompare> files = List.of(file1, file2, file3, file4, file5);

		files.stream().sorted(Comparator.comparing(file -> ((FileCompare) (file)).getName()).reversed())
				.forEach((file) -> System.out.println(file.getName()));
	}
}
