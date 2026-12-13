package com.core.chapter14;

public class GensCons {
	private double val;

	<T extends Number> GensCons(T arg) {
		val = arg.doubleValue();
	}

	void showVal() {
		System.out.println("val: " + val);
	}

	public static void main(String[] args){
		GensCons test = new GensCons(100);
		GensCons test2 = new GensCons(23.23F);
		test.showVal();
		test2.showVal();
	}
}
