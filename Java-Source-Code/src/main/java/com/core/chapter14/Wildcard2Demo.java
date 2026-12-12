package com.core.chapter14;

public class Wildcard2Demo {
	static class Stats<T extends Number> {
		T[] nums; // array of Number of subclass

		Stats(T[] nums) {
			this.nums = nums;
		}

		double average() {
			double sum = 0.0;
			for (int i = 0; i < nums.length; ++i) {
				sum += nums[i].doubleValue();
			}
			return sum/nums.length;
		}

		boolean sameAvg(Stats<?> ob) {
			if (average() == ob.average()) {
				return true;
			}
			return false;
		}
	}

	public static void main(String[] args){
		Integer iNums[] = {1, 2, 3, 4, 5};
		Stats<Integer> iOb = new Stats<>(iNums);
		double v = iOb.average();
		System.out.println("iOb average is: " + v);

		Double dNums[] = {1.1, 2.2, 3.3, 4.4, 5.5};
		Stats<Double> dOb = new Stats<>(dNums);
		double w = dOb.average();
		System.out.println("dOb average is: " + w);

		Float fNums[] = {1.0F, 2.0F, 3.0F, 4.0F, 5.0F};
		Stats<Float> fOb = new Stats<>(fNums);
		double z = fOb.average();
		System.out.println("fOb average is: " + z);

		System.out.println("Averages of iOb and dOb " );
		if (iOb.sameAvg(dOb)) {
			System.out.println("are the same");
		} else {
			System.out.println("are not the same");
		}

		System.out.println("Averages of iOb and fOb ");
		if (iOb.sameAvg(fOb)) {
			System.out.println("are the same.");
		} else {
			System.out.println("are not the same.");
		}
	}
}
