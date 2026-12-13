package com.core.chapter14;

import static com.core.chapter14.GenMathDemo.isIn;

public class GenMethDemo {
	// Determine if an object is in an array
	static <T extends Comparable<T>, V extends T> boolean isIN(T x, V[] y) {
		for (int i = 0; i < y.length; ++i) {
			if (x.equals(y[i])) return true;
		}

		return false;
	}

	public static void main(String[] args){
		// Use isIn() in Integers
		Integer nums[] = {1, -2, 3, 4, 5};

		if (isIn(4, nums)) {
			System.out.println("4 is in nums");
		}

		if (!isIn(7, nums)) {
			System.out.println("7 not in nums");
		}

		System.out.println();

		// Use isIn() on Strings
		String strs[] = {"one", "two", "three", "four", "five", "six", "seven"};

		if (isIn("two", strs)) {
			System.out.println("Two is in strs");
		}

		if (!isIn("eight", strs)) {
			System.out.println("Eight not in strs");
		}

		//if (isIn("two", nums)) {
		//	System.out.println("Two not in nums");
		//}
	}
}
