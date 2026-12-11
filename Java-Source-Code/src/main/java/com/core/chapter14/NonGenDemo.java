package com.core.chapter14;

public class NonGenDemo {
  static class NonGen {
    Object ob; // ob is now of type Object

    NonGen(Object ob) {
      this.ob = ob;
    }

    Object getOb() {
      return this.ob;
    }

    // Show type of ob
    void showType() {
      System.out.println("Type of ob is: " + ob.getClass().getName());
    }
  }

  public static void main(String[] args){
    NonGen iOb;
    iOb = new NonGen(20);
    iOb.showType();
	int v = (Integer) iOb.getOb();
	System.out.println("Value is: " + v);

	System.out.println();
	NonGen strOb = new NonGen("Non Generics Test");
	strOb.showType();
	String str = (String) strOb.getOb();
	System.out.println("Value: " + str);

	// This compiles, but is conceptually wrong!
	iOb = strOb;
	//v = (Integer) iOb.getOb();
  }
}
