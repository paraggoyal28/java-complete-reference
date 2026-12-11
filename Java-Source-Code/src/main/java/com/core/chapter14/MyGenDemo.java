package com.core.chapter14;


public class MyGenDemo {
	static class Gen<T> {
		T ob;

		Gen(T ob) {
			this.ob = ob;
		}

		T getOb() {
			return this.ob;
		}

		void showType() {
			System.out.println("Type of ob" + ob.getClass().getSimpleName());
		}
	}


	public static void main(String[] args){
		Gen<Integer> iOb;
		iOb = new Gen<Integer>(234);
		iOb.showType();
		int v = iOb.getOb();
		System.out.println("Value: " + v);
		System.out.println();
		Gen<String> strOb = new Gen<String>("Generics Test");
		strOb.showType();
		String str = strOb.getOb();
		System.out.println("Value: " + str);
	}
}
