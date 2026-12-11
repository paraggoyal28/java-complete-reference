package com.core.chapter14;

public class BoundsDemo {
	static class Stats<T extends Number> {
		T[] nums;
		Stats(T[] o) {
			nums = o;
		}

		double average() {
			double sum = 0.0;
			for (int i = 0; i < nums.length; ++i) {
				sum += nums[i].doubleValue();
			}
			return sum/nums.length;
		}
	}

	public static void main(String[] args){
		Integer iNums[] = {1, 2, 3, 4, 5};
		Stats<Integer> iOb = new Stats<>(iNums);
		double v = iOb.average();
		System.out.println("iOb average is: " + v);

		Double dNums[] = {1.2, 2.3, 4.3, 453.2};
		Stats<Double> dOb = new Stats<>(dNums);
		double w = dOb.average();
		System.out.println("dob average is: " + w);

		// This won't compile
	//	String strOb[] = {"1", "2", "3"};
		//Stats<String> strOb = new Stats<String>(strOb);

	}
}
