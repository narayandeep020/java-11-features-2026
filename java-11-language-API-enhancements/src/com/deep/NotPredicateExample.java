package com.deep;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class NotPredicateExample {

	public static void main(String[] args) {

		List<String> list = List.of("Java", "\n", "HTML", " ");

		list.stream().filter(Predicate.not(String::isBlank))
		.collect(Collectors.toList())
		.forEach(System.out::println);
	}
}
