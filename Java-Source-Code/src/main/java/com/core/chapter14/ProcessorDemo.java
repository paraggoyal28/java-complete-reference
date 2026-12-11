package com.core.chapter14;

interface MyInt {
  void doSomething();
}

class MyClassDemo {
  void print() {
    System.out.println("From myclass");
  }
}


class Combined extends MyClassDemo implements  MyInt {
  @Override
  public void doSomething() {
    System.out.println("From Combined");
  }
}

public class ProcessorDemo<T extends MyClassDemo & MyInt> {
  void process(T value) {
    value.doSomething();
    value.print();
  }
  public static void main(String[] args){
    ProcessorDemo<Combined> myProcessor = new ProcessorDemo<>();
    myProcessor.process(new Combined());
  }
}


