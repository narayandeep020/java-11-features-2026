package com.deep.stringMethods;

import java.nio.file.Files;
import java.nio.file.Path;

public class FilesReadWriteStringExample {

	public static void main(String[] args) throws Exception {

		Path filePath = Path.of("E:\\2026_java_notes\\example.txt");

		Files.writeString(filePath, "Java-11-Features in September 2018 ");

		String content = Files.readString(filePath);
		System.out.println("File Content: " + content);
	}

}
