package com.core.chapter14;

public class HierDemo4 {
	static class NonGen {
		int num;

		NonGen(int i) {
			num = i;
		}

		int getNum() {
			return num;
		}
	}

	static class Generic<T> extends NonGen {
		T ob;

		Generic(T ob, int i) {
			super(i);
			this.ob = ob;
		}

		T getOb() {
			return ob;
		}
	}

	public static void main(String[] args) {
		Generic<String> w = new Generic<>("Hello", 43);
		System.out.print(w.getOb() + " ");
		System.out.println(w.getNum());
	}
}
