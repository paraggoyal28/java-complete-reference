package com.core.chapter14;

interface MinMaxDemo<T extends Comparable<T>> {
	T min();
	T max();
}

class MyClassMyDemo<T extends Comparable<T>> implements MinMaxDemo<T> {
	T[] vals;

	MyClassMyDemo(T[] o) {
		this.vals = o;
	}

	public T min() {
		T v = vals[0];
		for (int i = 1; i < vals.length; ++i) {
			if (vals[i].compareTo(v) < 0) v = vals[i];
		}
		return v;
	}

	public T max() {
		T v = vals[0];
		for (int i = 1; i < vals.length; ++i) {
			if (vals[i].compareTo(v) > 0) v = vals[i];
		}
		return v;
	}
}

public class MyClassCompare {
    public static void main(String[] args){
		Integer iNums[] = {2, 3, 4, 8, 9, 10, 34, 24};
		Character cNums[] = {'h', 'r', 't', 'g', 's', 'p'};

		MyClassMyDemo<Integer> iOb = new MyClassMyDemo<>(iNums);
		MyClassMyDemo<Character> cob = new MyClassMyDemo<>(cNums);

		System.out.println("Max value in inums: " + iOb.max());
		System.out.println("Min value in inums: " + iOb.min());

		System.out.println("Max value in cNums: " + cob.max());
		System.out.println("Min value in cNums: " + cob.min());
    }

	// Now implement MinMax
}
