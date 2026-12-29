package com.deep;

import java.nio.file.Paths;

import jdk.jfr.Recording;

public class JfrExample {

	public static void main(String[] args) throws Exception {

		try (Recording rec = new Recording()) {

			rec.start();
			System.out.println("Hello Java-11");
			Thread.sleep(2000);

			rec.stop();
			rec.dump(Paths.get("recording.jfr"));
		}
	}
}
