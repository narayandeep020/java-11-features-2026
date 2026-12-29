package com.deep;

public class OuterClass {

	private String outerField = "Outer Field";

	class InnerClass {
		private String innerField = "Inner Field";

		void accessOuter() {
			System.out.println(outerField);
		}
	}

	void accessInner() {
		InnerClass inner = new InnerClass();

		System.out.println(inner.innerField);
	}

	public static void main(String[] args) {

		OuterClass outer = new OuterClass();

		OuterClass.InnerClass inner = outer.new InnerClass();

		outer.accessInner();
		inner.accessOuter();
	}
}
