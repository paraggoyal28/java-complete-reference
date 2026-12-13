package com.core.chapter14;

public class RawTypeDemo {
	static class Gen<T> {
		T ob; // declare an object of type T

		Gen(T o) {
			this.ob = o;
		}

		T getOb() {
			return ob;
		}
	}

	public static void main(String[] args){
		Gen<Integer> iOb = new Gen<>(88);

		Gen<String> strOb = new Gen<>("My str");

		Gen raw = new Gen(Double.valueOf(98.3));

		double d = (Double) raw.getOb();

		System.out.println("Value: " + d);

		//int i = (Integer) raw.getOb();

		strOb = raw;

	//	String str = strOb.getOb();

		raw = iOb;
//
//		d = (Double) raw.getOb();

//		System.out.println(d);
	}
}
