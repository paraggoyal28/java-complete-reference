package com.core.chapter14;

public class HierDemo5 {
	static class Generic<T> {
		T ob;

		Generic(T ob) {
			this.ob = ob;
		}

		T getOb() {
			return ob;
		}
	}

	static class Generic2<T> extends Generic<T> {
		Generic2(T ob) {
			super(ob);
		}
	}

	public static void main(String[] args){
		Generic<Integer> iOb = new Generic<>(45);
		Generic2<Integer> iOb2 = new Generic2<>(98);
		Generic2<String> strOb2 = new Generic2<>("Generics Test");
		if (iOb2 instanceof Generic2<?>) {
			System.out.println("iOb2 is an instance of Generic2");
		}

		if (iOb2 instanceof Generic<?>) {
			System.out.println("iOb is an instance of Generic");
		}

		System.out.println();

		// see if strOb2 is a Gen2
		if (strOb2 instanceof Generic2<?>) {
			System.out.println("strOb2 is instance of Generic2");
		}

		if (strOb2 instanceof Generic<?>) {
			System.out.println("strob2 is instance of Generic");
		}

		System.out.println();

		if (iOb instanceof Generic2<?>) {
			System.out.println("iOb instance of Generic2");
		}

		if (iOb instanceof Generic<?>) {
			System.out.println("iOb instance of Generic");
		}

	//	if (iOb instanceof Generic2<Integer>) {
	//		System.out.println("iOb2 instance of Generic2");
	//	}
	}
}
