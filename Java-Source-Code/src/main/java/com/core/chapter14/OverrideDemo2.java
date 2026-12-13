package com.core.chapter14;

public class OverrideDemo2 {
	static class Gen<T> {
		T ob;
		Gen(T ob) {
			this.ob = ob;
		}

		T getOb() {
			return this.ob;
		}
	}

	static class Gen2<T> extends Gen<T> {
		Gen2(T o) {
			super(o);
		}

		T getOb() {
			return this.ob;
		}
	}

	// Demonstrate generic method override
	public static void main(String[] args){
		// create a Gen object for Integer<>
		Gen<Integer> iOb = new Gen<>(23);

		// Create a Gen object for double
		Gen2<Integer> iOb2 = new Gen2<>(35);

		// create a Gen object for string
		Gen2<String> strOb = new Gen2<>("This is test");

		System.out.println(iOb.getOb());
		System.out.println(iOb2.getOb());
		System.out.println(strOb.getOb());
	}
}
