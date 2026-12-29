package com.deep;

import java.util.List;

public class CollectionToArrayExample {

	public static void main(String[] args) {

		List<String> list = List.of("Java", "11", "Features");

		String[] str = list.toArray(String[]::new);

		for (String item : str) {
			System.out.println(item);
		}
	}
}
