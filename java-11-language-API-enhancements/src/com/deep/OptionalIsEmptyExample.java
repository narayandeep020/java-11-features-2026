package com.deep;

import java.util.Optional;

public class OptionalIsEmptyExample {

	public static void main(String[] args) {

		Optional<String> optional = Optional.empty();
		System.out.println(optional.isEmpty());

		optional = Optional.of("Java 11");
		System.out.println(optional.isEmpty());
	}

}
