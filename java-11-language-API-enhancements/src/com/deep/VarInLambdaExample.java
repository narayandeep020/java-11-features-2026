package com.deep;

import java.util.List;
import java.util.function.Consumer;

public class VarInLambdaExample {

	public static void main(String[] agrs) {

		List<String> list = List.of("Java", "11", "Features");

		Consumer<String> consumer = (var item) -> System.out.println(item);

		list.forEach(consumer);
	}
}
