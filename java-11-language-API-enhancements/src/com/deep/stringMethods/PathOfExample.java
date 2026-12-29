package com.deep.stringMethods;

import java.nio.file.Path;

public class PathOfExample {

	public static void main(String[] args) {

		Path path = Path.of("example", "path", "file.txt");

		Path oldPath = Path.of("example/path/file.txt");

		System.out.println("Path of using Path.of: " + path);
		System.out.println("Path of using Path.get: " + oldPath);
	}
}
